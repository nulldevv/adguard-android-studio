param([switch] $Offline, [switch] $Clean, [switch] $Check)
$ErrorActionPreference = 'Stop'
$studioJdk = Join-Path $env:ProgramFiles 'Android\Android Studio\jbr'
if (Test-Path -LiteralPath "$studioJdk\bin\java.exe") { $env:JAVA_HOME = $studioJdk }
$sdk = $env:ANDROID_HOME
if (!$sdk) { $sdk = $env:ANDROID_SDK_ROOT }
if (!$sdk) { $sdk = Join-Path $env:LOCALAPPDATA 'Android\Sdk' }
$aapt = Join-Path $sdk 'build-tools\36.0.0\aapt2.exe'
if (!(Test-Path -LiteralPath $aapt)) { throw "Missing Android SDK Build Tools 36.0.0 at $sdk" }
$env:ANDROID_HOME = $sdk
$flags = @("-Pandroid.aapt2FromMavenOverride=$aapt", '--console=plain')
if ($Offline) { $flags += '--offline' }
$tasks = @()
if ($Clean) { $tasks += 'clean' }
if ($Check) { $tasks += @(':mobile:checkSource', ':tv:checkSource') }
$tasks += @(':mobile:assembleDebug', ':tv:assembleDebug')
& "$PSScriptRoot\gradlew.bat" -p $PSScriptRoot @flags @tasks
if ($LASTEXITCODE -ne 0) { throw "Gradle exited with $LASTEXITCODE" }
if ($Check) {
    & python "$PSScriptRoot\tools\check_apk.py"
    if ($LASTEXITCODE -ne 0) { throw "APK checks failed with $LASTEXITCODE" }
}
