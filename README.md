Курсовой проект «Автоматизация тестирования комплексного сервиса»
Автотесты для веб-сервиса покупки тура (aqa-shop.jar): UI-тесты на Selenide, проверки в БД (MySQL через Apache DBUtils), отчёты Allure.

Стек
Java 17

Gradle

Selenide 7.2.1

JUnit 5

Apache DBUtils + MySQL Connector

Allure (плагин + listener)

Docker / Docker Compose (MySQL 8)

Требования к окружению
JDK 17

Docker Desktop (Docker Compose)

Google Chrome (последняя стабильная версия)

Подготовка
Поднять MySQL:

docker compose up -d

Дождаться, пока контейнер diploma_mysql перейдёт в статус Up (10–15 секунд).

Проверить готовность:

docker exec diploma_mysql mysqladmin ping -u app -ppass

Должно быть mysqld is alive.

Запустить SUT:

java -jar artifacts/aqa-shop.jar

Дождаться строки Tomcat started on port(s): 8080.

Приложение доступно по адресу http://localhost:8080.

Запуск автотестов
Windows:

.\gradlew.bat test

Linux / macOS:

./gradlew test

Генерация Allure-отчёта
.\gradlew.bat allureServe

Отчёт откроется в браузере. Содержит шаги Selenide, скриншоты при падении, статусы тестов.

Структура проекта
Plan.md — план автоматизации тестирования.

Report.md — отчёт о тестировании.

Summary.md — отчёт об автоматизации.

artifacts/aqa-shop.jar — SUT.

src/test/java/ru/netology/shop/ — код автотестов:

data/DataHelper — тестовые данные (карты).

data/DbHelper — утилиты для работы с БД.

page/PaymentPage — Page Object формы оплаты.

tests/PaymentTest — тесты.

Найденные баги
Issue #3 — при отправке формы через Selenium данные не сохраняются в БД (при ручной отправке — сохраняются).

