Write-Host "==============================="
Write-Host "START LOCAL DB MODE"
Write-Host "==============================="

Copy-Item .env.local .env -Force

docker-compose --profile local-db up --build