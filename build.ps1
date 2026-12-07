.\mvnw.cmd clean test

if($LASTEXITCODE -ne 0){
    Write-Error "Echec des tests Maven. Code de sortie  : $LASTEXITCODE"
    exit 1
}
.

if($LASTEXITCODE -ne 0){
    Write-Error "Echec du Build Docker."
    exit 1
}

Write-Host "Test Maven & Build Réussie." -ForegroundColor Green
exit 0