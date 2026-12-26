<<<<<<< HEAD
# Money Tracker API

Spring Boot 3.3.5 + Java 17 + MySQL. Uses `BigDecimal` for money, DTO validation, service/repository layers, BCrypt password hashing, transactional balance updates, and a database row lock to reduce concurrent-update race conditions.

## 1. Requirements
- JDK 17+
- Maven 3.6+
- MySQL 8+

## 2. Database configuration
Create database (optional; Hibernate URL can create it):
```sql
CREATE DATABASE money_tracker;
```
Set environment variables before running, or edit `src/main/resources/application.properties`:
- `DB_URL` default: `jdbc:mysql://localhost:3306/money_tracker?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=Asia/Kolkata`
- `DB_USERNAME` default: `root`
- `DB_PASSWORD` default: empty
- `PORT` default: `8080`

For production, use `spring.jpa.hibernate.ddl-auto=validate` and manage schema with Flyway/Liquibase. Do not commit database passwords.

## 3. Run
```bash
mvn spring-boot:run
```
Or package:
```bash
mvn clean package
java -jar target/money-tracker-1.0.0.jar
```

## 4. API endpoints
Base URL: `http://localhost:8080`

### Register
`POST /api/auth/register`
```json
{"name":"Rahul","email":"rahul@example.com","password":"password123"}
```
Creates user and a zero opening balance. Password is BCrypt hashed.

### Login
`POST /api/auth/login`
```json
{"email":"rahul@example.com","password":"password123"}
```
Returns user information. **This starter currently does not issue a JWT or protect user-specific endpoints.** Security config permits requests for local learning/testing. Before real deployment, implement JWT/session authentication and derive the user ID from the authenticated principal rather than trusting `userId` supplied by a client.

### Add income
`POST /api/income`
```json
{"userId":1,"amount":2500.00,"incomeCategory":"SALARY","description":"Monthly salary"}
```
Optional `time` uses ISO-8601, e.g. `"2026-12-27T10:30:00"`; omitted time defaults to server time.

### Add expense
`POST /api/expenses`
```json
{"userId":1,"amount":350.00,"expenseCategory":"FOOD","description":"Lunch"}
```
Expense fails with HTTP 400 if balance is insufficient.

### Current balance
`GET /api/users/1/balance`

### Transaction history
`GET /api/users/1/transactions`

## 5. Available categories
Income: `SALARY, BONUS, BUSINESS, FREELANCING, BANK_INTEREST, FD_INTEREST, GIFT, FAMILY_SUPPORT, POCKET_MONEY, CASHBACK, REFUND, SCHOLARSHIP, ONLINE_EARNING, OTHER`

Expense: `FOOD, TRAVEL, SHOPPING, RENT, BILLS, ELECTRICITY, EDUCATION, HEALTH, ENTERTAINMENT, GROCERIES, FUEL, MOBILE_RECHARGE, SUBSCRIPTION, PERSONAL_CARE, OTHER`

## 6. Example flow
1. Register user -> response contains `userId`.
2. Add income of 2500 -> balance becomes 2500.
3. Add expense of 350 -> balance becomes 2150.
4. GET balance -> returns `2150.00`.
5. GET transactions -> newest transactions first.

## Important notes
- All amount values must be positive and support up to 2 decimal places.
- Do not use `double` for currency.
- Balance update and transaction insert happen in one database transaction: if saving the transaction fails, the balance update rolls back.
- This is a learning starter, not a production-ready financial service. Add JWT authorization, ownership checks, rate limiting, audit logging, database migrations, and integration tests before deployment.
=======
# money-tracker

Initial repository setup for Zip2Git.
>>>>>>> bf9dfdea39ade2348334fb34cbf3414b3ad307e7
