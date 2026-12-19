# Архітектура та розподіл відповідальності компонентів

Застосунок побудовано за багатошаровою архітектурою з чітким розмежуванням відповідальності між шарами:

* **Domain (`ua.edu.sumdu.coursework.domain`)**
    * Класи: `TravelPlan`, `Location`.
    * Відповідальність: об'єктно-реляційне відображення таблиць `travel_plans` та `locations`, збереження цілісності зв'язку `1:N`, робота з ідентифікаторами `UUID` та оптимістичним блокуванням (`version`).
![img.png](img.png)
* **Repository (`ua.edu.sumdu.coursework.repository`)**
    * Інтерфейси: `TravelPlanRepository`, `LocationRepository`.
    * Відповідальність: взаємодія з PostgreSQL через Spring Data JPA, виконання запитів пошуку, фільтрації (за датами, валютою, прапорцем `is_public`) та агрегацій без вбудованої бізнес-логіки.

* **Service (`ua.edu.sumdu.coursework.service`)**
    * Класи: `TravelPlanService`, `LocationService`, `TripAnalyticsService`.
    * Відповідальність: реалізація бізнес-логіки предметної області, керування транзакціями (`@Transactional`), розрахунок зведеного бюджету та виявлення перевитрат, перевірка логічної узгодженості дат перебування та координат маршруту.

* **Web (`ua.edu.sumdu.coursework.web`)**
    * Класи: `HomeController`, `TravelPlanController`, `LocationController`, `AdminController`, `GlobalExceptionHandler`.
    * Відповідальність: обробка HTTP-запитів, первинна валідація вхідних форм (`@Valid`), перетворення даних між формами (DTO) та сервісним шаром, передача моделей у шаблонізатор Thymeleaf, централізована обробка винятків (`403`, `404`, помилок цілісності БД).

* **DTO (`ua.edu.sumdu.coursework.dto`)**
    * Класи: `TravelPlanForm`, `TravelPlanFilter`, `LocationForm`.
    * Відповідальність: ізоляція моделей представлення від внутрішньої структури сутностей БД, інкапсуляція параметрів фільтрації та правил валідації полів форм.

* **Config (`ua.edu.sumdu.coursework.config`)**
    * Класи: `SecurityConfig`, `WebConfig`.
    * Відповідальність: налаштування автентифікації та авторизації засобами Spring Security, розмежування прав доступу між ролями `USER` (лише читання й аналітика) та `ADMIN` (повний контроль над даними й доступ до вузлів моніторингу).
