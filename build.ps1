$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force build/tools | Out-Null
$exports = @('--add-exports','java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED','--add-exports','java.base/jdk.internal.org.objectweb.asm.util=ALL-UNNAMED','--add-exports','java.base/jdk.internal.org.objectweb.asm.tree=ALL-UNNAMED','--add-exports','java.base/jdk.internal.org.objectweb.asm.tree.analysis=ALL-UNNAMED')
$files = @(Get-ChildItem tools/*.java | ForEach-Object { $_.FullName })
& javac @exports -encoding UTF-8 -d build/tools @files
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -Xmx3g @exports -cp build/tools Build @args
exit $LASTEXITCODE
