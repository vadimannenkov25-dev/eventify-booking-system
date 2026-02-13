Write-Host "==============================="
Write-Host "START DOCKER DB MODE"
Write-Host "==============================="

Copy-Item .env.docker .env -Force

docker-compose --profile container-db up --build