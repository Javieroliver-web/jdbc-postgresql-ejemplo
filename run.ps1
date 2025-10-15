param()

Write-Host "Compilando y ejecutando usando javac/java y el driver en lib/"

# Crear carpeta de salida
New-Item -ItemType Directory -Force -Path out | Out-Null

$driver = Join-Path -Path (Get-Location) -ChildPath 'lib\postgresql-42.7.8.jar'
if (-Not (Test-Path $driver)) {
	Write-Host "No se encontró el driver PostgreSQL en lib/. Asegúrate de tener lib/postgresql-42.7.8.jar"
	exit 1
}

Write-Host "Compilando fuente..."
javac -d out -cp $driver src\main\java\edu\jdbc\*.java
if ($LASTEXITCODE -ne 0) { Write-Host "Error al compilar"; exit $LASTEXITCODE }

Write-Host "Ejecutando..."
$cp = "out;$driver"
java -cp $cp edu.jdbc.Inicio
