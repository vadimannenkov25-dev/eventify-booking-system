@echo off
echo ===============================
echo START LOCAL DB MODE
echo ===============================

copy /Y .env.local .env

docker-compose --profile local-db up --build

pause