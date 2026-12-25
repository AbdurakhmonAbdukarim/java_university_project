# Furniture Warehouse (`SE122_FP_V3`)

Standalone modular Pure Java console application (no external frameworks) implementing a multilayer MVC architecture (`Entity → DAL → Service → Controller → View → Startup`) for **Furniture Warehouse**.

**Developer:** Abdurakhmon Abdukarimov (`Abdurakhmon_Abdukarimov@student.itpu.uz`)

## Build & Run (PowerShell)

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
$files = Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName }
javac --release 8 -d out $files
Copy-Item -Path src\main\resources\* -Destination out\ -Force

java -cp out com.epam.bsp.startup.Main
```

## Run Unit Tests (PowerShell)

```powershell
New-Item -ItemType Directory -Force -Path out_test | Out-Null
$mainFiles = Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName }
$testFiles = Get-ChildItem -Recurse -Filter *.java src\test\java | ForEach-Object { $_.FullName }
javac --release 8 -d out_test $mainFiles $testFiles
Copy-Item -Path src\main\resources\* -Destination out_test\ -Force
Copy-Item -Path src\test\resources\* -Destination out_test\ -Force

java -cp out_test com.epam.bsp.TestRunner
```
