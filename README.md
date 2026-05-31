# SauceDemo Automation Framework

## Project Overview

This project is an End-to-End Selenium Automation Framework developed for testing the SauceDemo web application.

The framework is built using:

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Extent Reports
- Data-Driven Testing (CSV)
- WebDriverManager

---

## Features

✅ Login Automation

✅ Product Selection

✅ Add Product to Cart

✅ Cart Validation

✅ Checkout Process Automation

✅ Data Driven Testing using CSV

✅ Screenshot Capture

✅ Extent Report Generation

✅ TestNG Listener Integration

---

## Project Structure

src
├── main
│ └── java
│ └── com.saucedemo.automation
│ ├── pages
│ └── utils
│
├── test
│ └── java
│ └── com.saucedemo.automation
│ ├── base
│ ├── listeners
│ └── tests

---

## Test Cases Implemented

### Login Tests

- Valid Login
- Invalid Login
- Data Driven Login

### Product Tests

- Add Product To Cart

### Cart Tests

- Verify Product In Cart

### Checkout Tests

- Complete Checkout Flow

---

## Reporting

The framework automatically generates:

- Extent Reports
- Screenshots on Pass/Fail

Generated folders:

reports/
screenshots/

---

## Technology Stack

| Tool | Version |
|--------|---------|
| Java | 17 |
| Selenium | 4.21.0 |
| TestNG | 7.10.2 |
| Maven | Latest |
| Extent Reports | 5.1.1 |

---

## How To Run

### Run Using Maven

```bash
mvn clean test
```

### Run Using TestNG

Open:

```text
testng.xml
```

Run the suite.

---

## Author

**Baliram Kumar**

B.Tech Computer Science & Engineering

Automation Testing Project
