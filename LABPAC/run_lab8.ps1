# ---------------------------
# 🚀 Auto Compile & Run (Double-click version)
# Project: LABPAC - Lab 8 (Jaothi)
# ---------------------------

$SRC_PATH = "src\th\ac\kmutt\cpe\algorithm\nantakorn\lab8\jaothi\Main.java"
$BIN_DIR  = "bin"
$CLASS_NAME = "th.ac.kmutt.cpe.algorithm.nantakorn.lab8.jaothi.Main"

# เปลี่ยนไปยังโฟลเดอร์ของสคริปต์ (ไม่ว่าจะรันจากที่ไหน)
Set-Location (Split-Path -Parent $MyInvocation.MyCommand.Definition)

# ถ้ายังไม่มี bin ให้สร้าง
if (!(Test-Path $BIN_DIR)) {
    New-Item -ItemType Directory -Path $BIN_DIR | Out-Null
    Write-Host "📁 Created bin directory"
}

# Compile
Write-Host "🧱 Compiling Java..."
javac -d $BIN_DIR -sourcepath src $SRC_PATH

if ($?) {
    Write-Host "✅ Compile Success!"
    Write-Host ""
    Write-Host "🚀 Running Program..."
    java -cp $BIN_DIR $CLASS_NAME
}
else {
    Write-Host "❌ Compile Failed."
}

Write-Host ""
Write-Host "Press any key to exit..."
[System.Console]::ReadKey() | Out-Null
