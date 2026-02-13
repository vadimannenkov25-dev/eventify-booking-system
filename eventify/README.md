_**🎟 Eventify — Event Booking System**_

Eventify — это веб-приложение для управления событиями и бронированием билетов.
Проект состоит из backend (Spring Boot), frontend (React) и базы данных PostgreSQL.
Поддерживаются два режима запуска: с локальной БД и с БД в Docker.

**🚀 Возможности:**

- Регистрация и аутентификация пользователей (JWT)
- Роли пользователей (USER / ADMIN)
- Создание и просмотр событий
- Бронирование билетов

- Уведомления пользователей:
  - Telegram уведомления  
  - Email уведомления
- Миграции базы данных через Flyway
- Swagger / OpenAPI документация

**🧱 Архитектура проекта**

Проект состоит из трёх контейнеров:
- backend — Spring Boot приложение
- frontend — React + Nginx
- postgres — PostgreSQL (используется только в docker-profile)

Docker Compose поддерживает два профиля:
- local-db — подключение к локальной PostgreSQL
- container-db — PostgreSQL запускается в Docker

**🛠 Технологический стек**

Backend:
- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Security + JWT
- Flyway
- PostgreSQL
- MapStruct
- Lombok
- Spring Mail
- Telegram Bots API
- Swagger (springdoc-openapi)

Frontend:
- React
- Nginx

Infrastructure:
- Docker
- Docker Compose
- PostgreSQL 15

📁 Структура проекта (кратко)    
eventify/   
├── backend/    (_Spring boot backend_)  
├── booking-ui/     (_React frontend_)  
├── docker-compose.yml  
├── .env.example    
├── .env.local  
├── .env.docker     
├── run-local.bat   
├── run-docker.bat  
└── README.md   

**⚙️ Переменные окружения**

Перед запуском проекта обязательно нужно подготовить файлы окружения.   
Скопировать пример:
````bash
cp .env.example .env.local
````
````bash
cp .env.example .env.docker
````

Заполнить значения в файлах:

`.env.local` — если у вас есть локальная PostgreSQL

`.env.docker` — для создания PostgreSQL в Docker

Обязательные параметры для изменения:

- Если у вас есть локальная PostgreSQL:

        DB_PORT - порт БД
        DB_NAME - Имя БД
        DB_USERNAME - Имя пользователя БД
        DB_PASS - пароль БД
        DB_URL - url ссылка БД
        USER_MAIL - ваш email
        MAIL_PASSWORD - app пароль приложения 16-ый
        TG_BOT_TOKEN - токен телеграм бота 
        TG_BOT_USERNAME - имя бота

- Если вы хотите автоматически создать PostgreSQL в Docker:

      USER_MAIL
      MAIL_PASSWORD
      TG_BOT_TOKEN
      TG_BOT_USERNAME

⚠️ Важно:
Файл `.env` создаётся автоматически батниками и не редактируется вручную.

**▶ Запуск проекта**    
_🖥 Локальная база данных (PostgreSQL установлен локально)_    

`run-local.bat` (cmd)    
`run-local.ps1` (powershell)

Используется:   
- Профиль `local-db`
- Подключение к PostgreSQL по адресу localhost:5432

_🐳 База данных в Docker_    
`run-docker.bat` (cmd)   
`run-docker.ps1` (powershell)

Используется:
- профиль `container-db`
- PostgreSQL запускается в Docker контейнере

_⏹ Остановка проекта_   
````bash
docker-compose down
````
- (Ctrl + C)
- `stop-all.bat` (cmd)

_Полная очистка контейнеров и volume (⚠️ только Docker-БД):_     
````bash
docker-compose down -v
````
- `reset-docker-db.bat` (cmd)

**👤 Пользователь по умолчанию**     
При первом запуске применяется миграция, создающая администратора:

    Email: admin@example.com
    Password: admin123
    Role: ADMIN

    - Пароль захеширован с использованием BCrypt.

**📜 Миграции базы данных**

- Для управления схемой БД используется Flyway.
- Все миграции находятся в backend/src/main/resources/db/migration
- Миграции применяются автоматически при старте приложения
- История хранится в таблице flyway_schema_history

**🔐 Безопасность**

- Аутентификация на основе JWT
- Пароли хранятся в BCrypt-хеше
- Защищённые эндпоинты через Spring Security
- Роли пользователей: USER, ADMIN

**📚 API документация**

- Swagger UI доступен по адресу:    
`http://localhost:8080/swagger-ui`

**👨‍💻 Автор**

Проект разработан в рамках учебного задания по Spring Framework.