@echo off
echo ===============================
echo START DOCKER DB MODE
echo ===============================

copy /Y .env.docker .env

docker-compose --profile container-db up --build

pause