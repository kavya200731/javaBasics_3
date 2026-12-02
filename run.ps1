$ErrorActionPreference = 'Stop'

$sections = @(
    [pscustomobject]@{ Name = 'Basic Input, Output & Operators'; Folder = 'Section1_BasicInputOutput' }
    [pscustomobject]@{ Name = 'Conditional Statements'; Folder = 'Section2_ConditionalStatements' }
    [pscustomobject]@{ Name = 'Switch Statements'; Folder = 'Section3_SwitchStatements' }
    [pscustomobject]@{ Name = 'Looping Statements'; Folder = 'Section4_LoopingStatements' }
    [pscustomobject]@{ Name = 'Number-Based Programs'; Folder = 'Section5_NumberBasedPrograms' }
    [pscustomobject]@{ Name = 'Pattern Programs'; Folder = 'Section6_PatternPrograms' }
    [pscustomobject]@{ Name = 'Array Programs'; Folder = 'Section7_ArrayPrograms' }
)

$javac = Get-Command javac -ErrorAction SilentlyContinue
$java = Get-Command java -ErrorAction SilentlyContinue
if ($null -eq $javac -or $null -eq $java) {
    Write-Error 'Java was not found on PATH. Install a JDK and restart the terminal.'
    exit 1
}

$buildDirectory = Join-Path $env:TEMP 'JavaBasics3RunnerBuild'

while ($true) {
    Write-Host "`nJavaBasics3 - Select a section"
    for ($index = 0; $index -lt $sections.Count; $index++) {
        Write-Host ("{0}. {1}" -f ($index + 1), $sections[$index].Name)
    }
    Write-Host '0. Exit'

    $sectionChoice = Read-Host 'Section number'
    if ([string]::IsNullOrWhiteSpace($sectionChoice)) {
        break
    }
    if ($sectionChoice -eq '0') {
        break
    }
    $sectionNumber = 0
    if (-not [int]::TryParse($sectionChoice, [ref]$sectionNumber) -or
        $sectionNumber -lt 1 -or $sectionNumber -gt $sections.Count) {
        Write-Host 'Invalid section selection.' -ForegroundColor Yellow
        continue
    }

    $section = $sections[$sectionNumber - 1]
    $sectionPath = Join-Path $PSScriptRoot $section.Folder
    $programs = @(Get-ChildItem -LiteralPath $sectionPath -File -Filter '*.java' | Sort-Object Name)
    if ($programs.Count -eq 0) {
        Write-Host "No Java programs found in $($section.Folder)." -ForegroundColor Yellow
        continue
    }

    Write-Host "`n$($section.Name) - Select a program"
    for ($index = 0; $index -lt $programs.Count; $index++) {
        Write-Host ("{0}. {1}" -f ($index + 1), $programs[$index].BaseName)
    }
    Write-Host '0. Back to sections'

    $programChoice = Read-Host 'Program number'
    if ([string]::IsNullOrWhiteSpace($programChoice)) {
        break
    }
    if ($programChoice -eq '0') {
        continue
    }
    $programNumber = 0
    if (-not [int]::TryParse($programChoice, [ref]$programNumber) -or
        $programNumber -lt 1 -or $programNumber -gt $programs.Count) {
        Write-Host 'Invalid program selection.' -ForegroundColor Yellow
        continue
    }

    $program = $programs[$programNumber - 1]
    if (-not (Test-Path -LiteralPath $buildDirectory)) {
        New-Item -ItemType Directory -Path $buildDirectory -Force | Out-Null
    }

    Write-Host "`nCompiling $($program.Name)..."
    & $javac.Source -Xlint:all -Werror -d $buildDirectory $program.FullName
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Compilation failed with exit code $LASTEXITCODE." -ForegroundColor Red
        continue
    }

    $className = $program.BaseName
    Write-Host "`nRunning $className. Enter input when prompted; press Ctrl+C to stop.`n"
    & $java.Source -cp $buildDirectory $className
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Program exited with code $LASTEXITCODE." -ForegroundColor Yellow
    }
}
