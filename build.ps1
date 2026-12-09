$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$work = Join-Path $env:TEMP "realdark_build"
$jdk = "C:\Program Files\Microsoft\jdk-17.0.21.103-hotspot\bin"
$bt = "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
$androidJar = "$env:LOCALAPPDATA\Android\Sdk\platforms\android-35\android.jar"
$ks = Join-Path $root "realdark.jks"
$outApk = Join-Path $root "RealAmoledDark_v1.0_by_Darkozof.apk"

Remove-Item -Recurse -Force $work -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path "$work\classes", "$work\res_compiled", "$work\dex" | Out-Null
Copy-Item "$root\src" "$work\src" -Recurse -Force
Copy-Item "$root\stubs" "$work\stubs" -Recurse -Force
Copy-Item "$root\res" "$work\res" -Recurse -Force
Copy-Item "$root\assets" "$work\assets" -Recurse -Force
Copy-Item "$root\AndroidManifest.xml" "$work\AndroidManifest.xml" -Force

$javaFiles = @(Get-ChildItem "$work\stubs" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }) + @(Get-ChildItem "$work\src" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })
& "$jdk\javac.exe" -encoding UTF-8 --release 11 -cp $androidJar -d "$work\classes" @javaFiles
if ($LASTEXITCODE -ne 0) { throw "javac failed" }

$modClasses = Get-ChildItem "$work\classes\com" -Recurse -Filter "*.class" | ForEach-Object { $_.FullName }
& "$bt\d8.bat" --min-api 26 --lib $androidJar --output "$work\dex" @modClasses
if ($LASTEXITCODE -ne 0) { throw "d8 failed" }

& "$bt\aapt2.exe" compile --dir "$work\res" -o "$work\res_compiled\res.zip"
if ($LASTEXITCODE -ne 0) { throw "aapt2 compile failed" }
& "$bt\aapt2.exe" link -I $androidJar --manifest "$work\AndroidManifest.xml" -A "$work\assets" -o "$work\unsigned.apk" "$work\res_compiled\res.zip"
if ($LASTEXITCODE -ne 0) { throw "aapt2 link failed" }

Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::Open("$work\unsigned.apk", [System.IO.Compression.ZipArchiveMode]::Update)
[System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, "$work\dex\classes.dex", "classes.dex", [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null
$zip.Dispose()

& "$bt\zipalign.exe" -f 4 "$work\unsigned.apk" "$work\aligned.apk"
if ($LASTEXITCODE -ne 0) { throw "zipalign failed" }

$workKs = Join-Path $work "realdark.jks"
if (Test-Path $ks) {
    Copy-Item $ks $workKs -Force
} else {
    & "$jdk\keytool.exe" -genkeypair -v -keystore $workKs -alias realdark -keyalg RSA -keysize 2048 -validity 10000 -storepass dark1234 -keypass dark1234 -dname "CN=RealAmoledDark, O=Darkozof"
    if ($LASTEXITCODE -ne 0) { throw "keytool failed" }
    Copy-Item $workKs $ks -Force
}

$workOut = Join-Path $work "RealAmoledDark_v1.0_by_Darkozof.apk"
& "$bt\apksigner.bat" sign --v2-signing-enabled true --v3-signing-enabled true --ks $workKs --ks-key-alias realdark --ks-pass pass:dark1234 --key-pass pass:dark1234 --out $workOut "$work\aligned.apk"
if ($LASTEXITCODE -ne 0) { throw "apksigner failed" }

& "$bt\apksigner.bat" verify --verbose $workOut
if ($LASTEXITCODE -ne 0) { throw "verify failed" }

Copy-Item $workOut $outApk -Force
Write-Host "Build OK: $outApk"
