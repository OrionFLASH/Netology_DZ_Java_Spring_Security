# Netology DZ: Spring Security Task 1

Учебный проект по заданию «Безопасное приложение» (Spring Security).

## Формулировка задачи

Реализовать Spring Boot приложение, в котором:
- есть как минимум один публичный endpoint без авторизации;
- все остальные endpoint доступны только после авторизации;
- используется стандартная форма входа Spring Security.

Оригинал задания: [Netology - task1](https://github.com/netology-code/jd-homeworks/blob/master/spring_security/task1/README.md)

## Структура проекта

- `src/main/java/ru/netology/secureapp` — исходный код приложения.
- `src/main/java/ru/netology/secureapp/config/SecurityConfig.java` — настройки доступа и авторизации.
- `src/main/java/ru/netology/secureapp/controller/AppController.java` — контроллер с endpoint.
- `src/main/resources/application.properties` — базовые параметры запуска.
- `src/test/java/ru/netology/secureapp` — автотест загрузки контекста.
- `Docs/task1_source_README.md` — сохранённый исходный текст задания.
- `.env.example` — пример переменных окружения для логина/пароля.

## Реализованное решение

1. Добавлена зависимость `spring-boot-starter-security`.
2. Настроена безопасность через `SecurityFilterChain`:
   - `GET /public` доступен без авторизации;
   - любой другой endpoint требует входа.
3. Включена стандартная форма логина Spring Security.
4. Добавлен пользователь в `InMemoryUserDetailsManager`:
   - логин берётся из `APP_SECURITY_USER` (по умолчанию `netology`);
   - пароль берётся из `APP_SECURITY_PASSWORD` (по умолчанию `netology_pass`).

## Переменные и ключевые методы

- `APP_SECURITY_USER` — имя пользователя для входа.
- `APP_SECURITY_PASSWORD` — пароль пользователя.
- `SecurityConfig#securityFilterChain(HttpSecurity)` — задаёт правила доступа.
- `SecurityConfig#userDetailsService()` — создаёт тестового пользователя.
- `AppController#publicEndpoint()` — публичный endpoint.
- `AppController#privateEndpoint()` — защищённый endpoint.

Пример использования:
1. Открыть `http://localhost:8080/public` — ответ доступен сразу.
2. Открыть `http://localhost:8080/private` — произойдёт редирект на форму входа.
3. Войти под учётными данными из переменных окружения и повторно открыть `/private`.

## Установка и запуск

1. Убедитесь, что установлен JDK 17+ и Maven 3.9+.
2. (Опционально) создайте файл `.env` на основе `.env.example`.
3. Соберите и протестируйте проект:
   ```bash
   mvn clean test
   ```
4. Запустите приложение:
   ```bash
   mvn spring-boot:run
   ```

## Сценарии ручной проверки

- **Публичный доступ**: `GET /public` возвращает текст без запроса логина.
- **Ограничение доступа**: `GET /private` без сессии отправляет на страницу логина.
- **Авторизация**: после успешного входа `GET /private` возвращает защищённый ответ.

## Проверка соответствия заданию

- Требование про наличие контроллера с несколькими endpoint выполнено (`/public`, `/private`).
- Зависимость `spring-boot-starter-security` подключена.
- Используется стандартная форма логина Spring Security (`/login`).
- Минимум один endpoint доступен без авторизации (`/public`), остальные защищены.

## Результаты тестирования

Проверка выполнена 19.04.2026:
- `mvn test` — успешно (`BUILD SUCCESS`).
- `GET /public` — `200 OK`, ответ доступен без входа.
- `GET /private` без авторизации — `302 Found` с редиректом на `/login`.

## История версий

- **v0.0.1**
  - создан минимальный Spring Boot проект под задание;
  - добавлена настройка Spring Security с публичным и закрытым endpoint;
  - оформлена документация и сохранён исходный текст задания в `Docs`.
- **v0.0.2**
  - проведена повторная валидация соответствия требованиям задания;
  - добавлен в `README.md` формальный чек-лист соответствия и результаты тестирования.
