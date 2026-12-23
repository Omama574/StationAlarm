<#
  Android strings.xml translation validator (StationAlarm).

  Usage:
    powershell -NoProfile -ExecutionPolicy Bypass -File validate.ps1 -Source <source.xml> -Target <strings.xml> [-Script Kannada]

  -Script is a .NET Unicode block name (Kannada, Arabic, Cyrillic, Thai, Hebrew, ...). When given, at least 60 % of the
  letters in the translated prose must belong to that script (catches untranslated / wrong-language output).

  Exit code 0 = PASS (warnings allowed), 1 = FAIL.
#>
param(
  [Parameter(Mandatory = $true)][string]$Source,
  [Parameter(Mandatory = $true)][string]$Target,
  [string]$Script = ''
)

$fails = New-Object System.Collections.Generic.List[string]
$warns = New-Object System.Collections.Generic.List[string]

function Read-Resources([string]$path) {
  $bytes = [System.IO.File]::ReadAllBytes($path)
  if ($bytes.Length -ge 3 -and $bytes[0] -eq 0xEF -and $bytes[1] -eq 0xBB -and $bytes[2] -eq 0xBF) { $script:fails.Add("BOM: file must be UTF-8 without BOM: $path") }
  $text = [System.Text.Encoding]::UTF8.GetString($bytes)
  try { $xml = New-Object System.Xml.XmlDocument; $xml.LoadXml($text) } catch { $script:fails.Add("XML not well-formed: $path :: $($_.Exception.Message)"); return $null }
  if ($xml.DocumentElement.LocalName -ne 'resources') { $script:fails.Add("root element must be <resources> in $path") }
  $map = [ordered]@{}
  foreach ($n in $xml.DocumentElement.ChildNodes) {
    if ($n.NodeType -eq 'Comment') { continue }
    if ($n.NodeType -ne 'Element') { continue }
    if ($n.LocalName -ne 'string') { $script:fails.Add("unexpected element <$($n.LocalName)> in $path (only <string> is allowed)"); continue }
    $name = $n.GetAttribute('name')
    if ($map.Contains($name)) { $script:fails.Add("duplicate key: $name") }
    $map[$name] = $n.InnerText
  }
  return $map
}

$src = Read-Resources $Source
$tgt = Read-Resources $Target
if ($null -eq $src -or $null -eq $tgt) { $fails | ForEach-Object { "FAIL  $_" }; exit 1 }

# 1. exact key parity
$missing = @($src.Keys | Where-Object { -not $tgt.Contains($_) })
$extra   = @($tgt.Keys | Where-Object { -not $src.Contains($_) })
if ($missing.Count) { $fails.Add("missing $($missing.Count) key(s): " + ($missing -join ', ')) }
if ($extra.Count)   { $fails.Add("extra $($extra.Count) key(s) not in source: " + ($extra -join ', ')) }

$tokenRe = '%(?:\d+\$)?[sdf]'
$brand = @('StationAlarm', 'LocationIQ.com', 'https://play.google.com/store/apps/details?id=%s')
$identicalOk = @('app_name', 'share_app_subject', 'nav_drawer_app_version_format', 'about_copyright_format', 'alarm_config_reminder_counter_format')
$identical = New-Object System.Collections.Generic.List[string]
$prose = New-Object System.Text.StringBuilder

foreach ($k in $src.Keys) {
  if (-not $tgt.Contains($k)) { continue }
  $s = $src[$k]; $t = $tgt[$k]
  if ([string]::IsNullOrWhiteSpace($t)) { $fails.Add("[$k] empty translation"); continue }

  # 2. format placeholders must match exactly (as a multiset)
  $sTok = @([regex]::Matches($s, $tokenRe) | ForEach-Object { $_.Value } | Sort-Object)
  $tTok = @([regex]::Matches($t, $tokenRe) | ForEach-Object { $_.Value } | Sort-Object)
  if (($sTok -join '|') -ne ($tTok -join '|')) { $fails.Add("[$k] placeholders differ: source [$($sTok -join ' ')] vs target [$($tTok -join ' ')]") }

  # 3. no stray '%' that could be read as a format specifier
  foreach ($m in [regex]::Matches($t, '%')) {
    $i = $m.Index
    if ([regex]::IsMatch($t.Substring($i), '^' + $tokenRe)) { continue }
    $prev = if ($i -gt 0) { $t[$i - 1] } else { [char]0 }
    $next = if ($i + 1 -lt $t.Length) { $t[$i + 1] } else { [char]0 }
    $prevOk = [char]::IsDigit($prev) -or [char]::IsWhiteSpace($prev) -or $prev -eq [char]0x00A0 -or $prev -eq [char]0x202F
    # a percent sign that follows the number is fine whatever script comes next (e.g. 50%未満); it only must not be
    # followed by a digit, which would read as a format specifier ("%50")
    $nextOk = ($next -eq [char]0) -or -not [char]::IsDigit($next)
    if (-not ($prevOk -and $nextOk)) { $fails.Add("[$k] suspicious '%' at position ${i} (keep the percent sign AFTER the number, e.g. 50%): $t") }
  }

  if ([regex]::IsMatch($t, '%(?![sdf%]|\d+\$)[ #+0,(\-]*[A-Za-z]')) { $fails.Add("[$k] a '%' followed by a space/flag and a letter reads as a format specifier (lint StringFormatInvalid); put the % at the end of the phrase or write the number in words: $t") }
  # 4. Android resource escaping
  if ([regex]::IsMatch($t, "(?<!\\)'")) { $fails.Add("[$k] unescaped apostrophe (use \' or the typographic ’): $t") }
  if ([regex]::IsMatch($t, '(?<!\\)"')) { $fails.Add("[$k] unescaped ASCII double quote (put a backslash before it, or use typographic quotes): $t") }
  if ($t -match '^[@?]') { $fails.Add("[$k] must not start with '@' or '?' (escape as \@ or \?)") }
  if ($t -match "[\r\n]") { $fails.Add("[$k] contains a raw line break; use the two characters \n instead") }
  if ($t -match '\\(?![nt\\''"@?u])') { $fails.Add("[$k] contains an unknown backslash escape: $t") }

  # 5. \n count
  $sN = ([regex]::Matches($s, '\\n')).Count; $tN = ([regex]::Matches($t, '\\n')).Count
  if ($sN -ne $tN) { $fails.Add("[$k] number of \n differs: source $sN vs target $tN") }

  # 6. brand / URL tokens must survive verbatim
  foreach ($b in $brand) { if ($s.Contains($b) -and -not $t.Contains($b)) { $fails.Add("[$k] must keep '$b' verbatim") } }

  # 7. untranslated (identical to English) -> warning only
  if ($t -ceq $s -and ($identicalOk -notcontains $k) -and ($s -match '[A-Za-z]{3,}')) { $identical.Add($k) }

  # collect prose (without brand/url/format tokens) for the script check
  $p = $t
  foreach ($b in $brand) { $p = $p.Replace($b, ' ') }
  $p = [regex]::Replace($p, $tokenRe, ' ')
  [void]$prose.Append($p).Append(' ')
}

if ($identical.Count -gt 0) { $warns.Add("$($identical.Count) string(s) identical to English (check they are intentional): " + ($identical -join ', ')) }

# 8. script sanity
if ($Script -ne '') {
  $all = $prose.ToString()
  $letters = [regex]::Matches($all, '\p{L}').Count
  $inScript = 0
  try { $inScript = [regex]::Matches($all, "\p{Is$Script}").Count } catch { $fails.Add("unknown -Script block name '$Script'") }
  if ($letters -gt 0) {
    $ratio = $inScript / $letters
    if ($ratio -lt 0.6) { $fails.Add(("script check: only {0:P0} of letters are {1} (need >= 60 %); the text looks untranslated or in the wrong script" -f $ratio, $Script)) }
  }
}

"checked $($src.Count) source keys, $($tgt.Count) target keys"
foreach ($w in $warns) { "WARN  $w" }
if ($fails.Count -gt 0) { foreach ($f in $fails) { "FAIL  $f" }; "RESULT: FAIL ($($fails.Count) problem(s))"; exit 1 }
"RESULT: PASS"
exit 0
