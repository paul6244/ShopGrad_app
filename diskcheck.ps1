$dirs = @(
  'C:\Users\ELITEBOOK\.gradle',
  'C:\Users\ELITEBOOK\.android',
  'C:\Users\ELITEBOOK\.cache',
  'C:\Users\ELITEBOOK\AppData\Local',
  'C:\Users\ELITEBOOK\AppData\Roaming',
  'C:\Program Files\Android',
  'C:\Users\ELITEBOOK\Downloads',
  'C:\Users\ELITEBOOK\.android-studio',
  'C:\Users\ELITEBOOK\.m2',
  'C:\Users\ELITEBOOK\.npm',
  'C:\Users\ELITEBOOK\.codeium'
)
foreach ($d in $dirs) {
  if (Test-Path $d) {
    $s = (Get-ChildItem $d -Recurse -File -Force -ErrorAction SilentlyContinue | Measure-Object Length -Sum).Sum
    "{0,8:N2} GB  {1}" -f ($s/1GB), $d
  }
}
