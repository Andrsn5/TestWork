```markdown
# Vacation Pay Calculator

Микросервис для расчёта отпускных выплат сотруднику на основе среднего заработка.
Реализован как REST API на Spring Boot (Java 11).

---

## 📌 Функциональность

Приложение предоставляет один HTTP API:

```

GET /calculate

```

### Возможности:
1. **Базовый расчёт отпускных**
   - По средней зарплате за 12 месяцев
   - По количеству дней отпуска

2. **Расширенный расчёт (доп. задание)**
   - С указанием точных дат отпуска
   - Исключение выходных и праздничных дней из расчёта

---

## 📐 Бизнес-логика расчёта

### Формула (согласно ТК РФ):

```

Среднедневной заработок = averageSalary / 12 / 29.3
Отпускные = среднедневной заработок × оплачиваемые дни

```

### Оплачиваемые дни:
- В базовом режиме — `vacationDays`
- В календарном режиме:
  - дни между `startDate` и `endDate`
  - **исключая**:
    - субботу и воскресенье
    - официальные праздничные дни РФ

---

## 🌐 API

### Endpoint
```

GET /calculate

```

### Параметры запроса

| Параметр        | Тип        | Обязательный | Описание |
|-----------------|------------|--------------|----------|
| averageSalary  | BigDecimal | ✅ | Средняя зарплата за 12 месяцев |
| vacationDays   | Integer    | ❌ | Количество дней отпуска |
| startDate      | LocalDate  | ❌ | Дата начала отпуска |
| endDate        | LocalDate  | ❌ | Дата окончания отпуска |

⚠️ Должен быть указан **либо `vacationDays`**, **либо `startDate + endDate`**.

---

### Примеры запросов

#### Базовый расчёт
```

GET /calculate?averageSalary=600000&vacationDays=14

```

#### С учётом дат
```

GET /calculate?averageSalary=600000&startDate=2025-07-01&endDate=2025-07-14

````

---

### Пример ответа

```json
{
  "vacationPay": 28668.94,
  "payableDays": 10
}
````

---

## 🏗 Архитектура

Используется **слоистая архитектура** и паттерны:

* Controller
* Service
* Strategy
* DTO
* Utility
* Unit Tests

### Структура проекта

```
src/main/java/ru/example/vacationcalculator
├── controller
│   └── VacationCalculatorController.java
│
├── service
│   ├── VacationCalculatorService.java
│   └── impl
│       └── VacationCalculatorServiceImpl.java
│
├── strategy
│   ├── VacationCalculationStrategy.java
│   ├── SimpleVacationCalculationStrategy.java
│   └── CalendarAwareVacationCalculationStrategy.java
│
├── dto
│   ├── VacationCalculationRequest.java
│   └── VacationCalculationResponse.java
│
├── util
│   └── HolidayCalendar.java
│
├── exception
│   ├── ValidationException.java
│   └── GlobalExceptionHandler.java
│
└── VacationCalculatorApplication.java
```

---

## 🧠 Паттерн Strategy

Для выбора алгоритма расчёта используется **Strategy Pattern**:

* `SimpleVacationCalculationStrategy`

    * применяется, если передано `vacationDays`
* `CalendarAwareVacationCalculationStrategy`

    * применяется, если переданы `startDate` и `endDate`

Выбор стратегии происходит в сервисе автоматически.

---

## 🧪 Тестирование

Используется:

* JUnit 5
* Mockito

### Покрытие тестами:

* корректный расчёт по количеству дней
* расчёт с выходными
* расчёт с праздничными днями
* пограничные случаи

Пример:

```
SimpleVacationCalculationStrategyTest
CalendarAwareVacationCalculationStrategyTest
```

---

## ⚙️ Технологии

* Java 11
* Spring Boot
* Spring Web
* Spring Validation
* Maven
* JUnit 5
* Mockito

---

## ▶️ Запуск приложения

```bash
mvn clean spring-boot:run
```

По умолчанию:

```
http://localhost:8080/calculate
```

---
