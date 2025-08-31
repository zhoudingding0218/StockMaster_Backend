# StockMaster: Inventory and Sales Management with Time Series Forecasting for Fashion Retail (Backend)

## Description
StockMaster backend provides RESTful APIs for managing products, sales orders, customers, and inventory, including inventory transactions. Forecast data is obtained from a separate Python based service using Flask and Prophet, which the backend queries via scheduled tasks. The backend also supports data analysis endpoints for sales trends, top-selling products, forecasted sales, and inventory risk alerts.

## Features
- **Product Management API:** Add, update, delete, and query product information.
- **Sales Order Management API:** Manage sales orders and track order status.
- **Customer Management API:** Store and manage customer information.
- **Inventory Management API:** Track current stock levels and record inventory transactions.
- **Forecasting API:** Provide time series forecast data for sales and inventory.
- **Forecasting API:** Retrieves time series forecast data for sales and inventory from an external Python service (Flask + Prophet) via scheduled backend tasks.


## Tech Stack
- Backend: Java, Spring Boot, MyBatis
- Database: MySQL
- API: RESTful endpoints for frontend consumption
- Build Tool: Maven

## Installation & Run

### Prerequisites
- JDK >= 11
- Maven >= 3.x
- MySQL database
- Running frontend (optional, for testing UI)

### Setup Database
1. Create a MySQL database, e.g., `stockMaster`.
2. Import the provided SQL file to create tables and initial data.
3. Configure Spring Boot Database Connection
Open backend/src/main/resources/application.yml and update the datasource:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/stockmaster_db?useSSL=false&serverTimezone=UTC
    username: your_db_username
    password: your_db_password
