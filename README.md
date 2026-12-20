# Travel Planner

Вебзастосунок для планування подорожей та аналізу туристичних маршрутів на базі Spring Framework.

## Технології
- Java 21, Spring Boot 3.4.1
- Spring MVC, Thymeleaf, Spring Security 6
- Spring Data JPA, PostgreSQL 16
- Spring Boot Actuator
- Docker Compose

## Запуск
1. `docker compose up -d`
2. `mvn spring-boot:run`
3. Відкрити http://localhost:8080

## Тестові акаунти
- `user / user` (ROLE_USER)
- `admin / admin` (ROLE_ADMIN)

## Тести
`mvn test` — 13 тестів, BUILD SUCCESS
