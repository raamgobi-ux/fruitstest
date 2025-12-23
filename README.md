# Fruit Test Service

## Overview
A lightweight service for tracking fruit inventory and pricing. Built with Spring Boot, it's designed to be simple, reliable, and easy to extend. Whether you're checking how much an apple costs or seeing if we're out of bananas, this authentic little service has you covered.

## Requirements
To run this application, you'll need:
- **Java**: JDK 17 or higher
- **Maven**: 3.6+ (optional, as the project includes the Maven Wrapper)

## Technologies
- **Framework**: Spring Boot 3.3.5
- **Build Tool**: Maven

## How to Run
You can run the app easily using the included Maven wrapper.

**On Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**On Linux/Mac:**
```bash
./mvnw spring-boot:run
```

The application will start on port **8080**.

## API Endpoints

### Get Price
Check the price of a specific fruit.
- **GET** `/fruits/{name}/price`
- Example: [http://localhost:8080/fruits/apple/price](http://localhost:8080/fruits/apple/price)

### Get Quantity
Check the stock quantity of a specific fruit.
- **GET** `/fruits/{name}/quantity`
- Example: [http://localhost:8080/fruits/banana/quantity](http://localhost:8080/fruits/banana/quantity)

## Testing
Run the integrated test suite to verify everything is working correctly:
```bash
./mvnw test
```
