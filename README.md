![Java](https://img.shields.io/badge/Java-21-orange)  
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)  
![Maven](https://img.shields.io/badge/Maven-latest-blue)  
![License](https://img.shields.io/badge/license-MIT-lightgrey)  
![Build](https://img.shields.io/badge/build-passing-success)  


# Wallet Service API

## Overview  
The **Wallet Service API** is a project that enables customer wallet management. It provides functionality to create wallets, check balances, perform deposits, withdrawals, transfers, and even retrieve historical balances at specific dates.

## Technologies Used  
- **Java 21**  
- **Spring Boot**  
- **Spring Data JPA**  
- **H2 Database (In-Memory)**  
- **JUnit 5 + Mockito** (unit testing)  
- **Bean Validation (@Valid)**  
- **Swagger OpenAPI**  

## Requirements  
Before running the project, ensure you have installed:  
- **Java 21**  
- **Maven (latest stable version)**  

## Installation & Running  

Clone the repository:  
```bash
git clone <repository-url>
```

Build the project with Maven:  
```bash
mvn clean package
```

Run the application:  
```bash
java -jar target/wallet-0.0.1-SNAPSHOT.jar
```

- The service will start by default on **port 8080**.  
- Base API path: `/api/v1/wallets`  

## API Documentation  

Once running, you can access the API documentation via Swagger:  
- [Swagger UI](http://localhost:8080/swagger-ui/index.html#)  
- [OpenAPI JSON](http://localhost:8080/v3/api-docs)  

### Main Endpoints  
- `GET /api/v1/wallets` → Get all wallets  
- `POST /api/v1/wallets` → Create a wallet  
- `POST /api/v1/wallets/{id}/withdraw` → Withdraw funds  
- `POST /api/v1/wallets/{id}/deposit` → Deposit funds  
- `POST /api/v1/wallets/transfer` → Transfer funds between wallets  
- `GET /api/v1/wallets/{id}` → Get wallet by ID  
- `GET /api/v1/wallets/{id}/balance` → Get current balance  
- `GET /api/v1/wallets/{id}/balance-at` → Get balance at a specific date and time  

## Database  

The system uses **H2 in-memory database**. No external database configuration is required.  

H2 Console is available at:  
[http://localhost:8080/h2-console](http://localhost:8080/h2-console)  

- JDBC URL: `jdbc:h2:mem:walletdb`  
- Username: `as`  
- Password: *(no password required)*  

## Usage  

** Within the project directory
**"src/main/resources/docs"**
there is a document called
**"UserManual.docx."** 
This document has a screenshot and is much richer in detail
than the README. To use the project, 
I recommend using the system by reading the document.**

If you prefer to make API calls via Postman, the collections are available in the following application directory: **"src/main/resources/docs/collections/"**

1. **Create a Wallet**  
   ```http
   POST /api/v1/wallets
   ```
   After execution, you’ll get the created wallet ID.  

2. **Check Wallets**  
   ```http
   GET /api/v1/wallets
   ```
   Returns a list of all wallets, including IDs for later operations.  

3. **Get Balance**  
   ```http
   GET /api/v1/wallets/{id}/balance
   ```

4. **Deposit / Withdraw**  
   ```http
   POST /api/v1/wallets/{id}/deposit
   POST /api/v1/wallets/{id}/withdraw
   ```

5. **Transfer Between Wallets**  
   ```http
   POST /api/v1/wallets/transfer
   ```

6. **Get Historical Balance**  
   ```http
   GET /api/v1/wallets/{id}/balance-at
   ```

## Architecture  

The project follows **Hexagonal Architecture (Ports & Adapters)**, ensuring:  
- Clear separation of responsibilities  
- Protection of the core domain from external frameworks  
- Reusability of the core use cases in other projects  

## Non-Functional Requirements  

- **Performance**: indexes were created on `ledger_entries` (`walletId`, `occurredAt`, and a composite index) to improve query speed.  
- **Traceability**: a `correlationId` is logged for each request, stored both in logs and in the database (`ledger_entries` table). Logs are written to `app.log`.  

## Trade-offs & Notes  

- Development was completed in **7 days**, mostly during evenings.  
- Some extra APIs were created (like *list all wallets*) for convenience.  
- Considerations were made about returning response bodies on wallet creation and whether to expose ledger endpoints, but these were kept minimal to stay within scope.  
