<#
  Ejecuta un programa del repositorio añadiendo automáticamente las librerías
  de la carpeta lib/ del proyecto al classpath.

  Uso:
    .\ejecutar.ps1 Tema1-Fundamentos\HolaMundo\src\HolaMundo.java
    .\ejecutar.ps1 Tema2-Objetos-y-Clases\actividad204a
      (si se indica una carpeta y solo hay un programa, se ejecuta ese;
       si hay varios, se muestra la lista)
#>
param([Parameter(Mandatory = $true)][string]$Ruta)

$ErrorActionPreference = 'Stop'
$item = Get-Item -LiteralPath $Ruta

if ($item.PSIsContainer) {
    $programas = @(Get-ChildItem -LiteralPath $item.FullName -Recurse -Filter *.java |
        Where-Object { Select-String -LiteralPath $_.FullName -Pattern '^\s*(public\s+)?(static\s+)?void\s+main\s*\(' -Quiet })
    if ($programas.Count -eq 1) {
        $item = $programas[0]
    } else {
        Write-Host "Programas disponibles en $($item.Name):"
        $programas | ForEach-Object { Write-Host "  $(Resolve-Path -Relative $_.FullName)" }
        exit 1
    }
}

# Busca la carpeta del proyecto (la que contiene src/)
$proyecto = $item.Directory
while ($proyecto -and -not (Test-Path (Join-Path $proyecto.FullName 'src'))) { $proyecto = $proyecto.Parent }

$cp = @()
if ($proyecto) {
    $lib = Join-Path $proyecto.FullName 'lib'
    if (Test-Path $lib) { $cp = Get-ChildItem $lib -Filter *.jar | ForEach-Object FullName }
}

if ($cp.Count -gt 0) {
    java -cp ($cp -join ';') $item.FullName
} else {
    java $item.FullName
}
