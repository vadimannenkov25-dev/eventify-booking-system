# Этап сборки
FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /app

# Копируем файлы для кэширования зависимостей
COPY build.gradle settings.gradle ./
COPY gradle ./gradle

# Скачиваем зависимости (используем кэш)
RUN gradle dependencies --no-daemon

# Копируем исходный код
COPY src ./src

# Собираем приложение
RUN gradle clean bootJar --no-daemon

# Финальный образ
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Устанавливаем время и переменные окружения
RUN apk add --no-cache tzdata
ENV TZ=Europe/Moscow

# Копируем собранный JAR
COPY --from=builder /app/build/libs/*.jar app.jar

# Создаем не-root пользователя
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Настройки Java
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75"

# Запуск приложения
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]