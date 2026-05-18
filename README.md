# Selenium Java Automation Framework

## Overview

This project is a scalable Selenium Automation Framework developed using Java, Selenium WebDriver, TestNG, and Maven.
The framework follows Page Object Model (POM) design pattern and supports end-to-end automation testing for web applications.

The framework is designed with reusable components, cross-browser execution support, retry mechanism, data-driven testing, and parallel execution capabilities.

---

# Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* Git
* GitHub
* WebDriverManager
* Extent Reports

---

# Framework Features

* Page Object Model (POM)
* Cross Browser Testing
* Parallel Execution
* Retry Analyzer
* Data Driven Testing
* Config File Handling
* Reusable Utilities
* Maven Project Structure
* TestNG Framework
* Extent Reports

---

# Project Structure

```text
selenium-java-framework
│
├── src/test/java
│   ├── base
│   ├── pages
│   ├── tests
│   ├── utils
│   └── listeners
│
├── src/main/resources
│   └── config.properties
│
├── reports
├── screenshots
│
├── testng.xml
├── pom.xml
├── Jenkinsfile
└── README.md
```

---

# Test Scenarios Covered

## Login Module

* Valid Login Test
* Invalid Login Test
* Locked User Validation
* Empty Username Validation
* Empty Password Validation

---

## Product Module

* Product Price Validation
* Product Title Validation
* Product Count Validation
* Sort Products By Name
* Sort Products By Price

---

## Cart Module

* Add Product To Cart
* Remove Product From Cart
* Cart Navigation Validation
* Cart Badge Validation

---

## Checkout Module

* Checkout Flow Validation
* Finish Order Validation
* Customer Information Validation

---

## Validation Scenarios

* Footer Validation
* Social Media Validation
* Browser Back Navigation
* Session Persistence Validation

---

# Framework Utilities

## ConfigReader

Reads test configuration from properties file.

## Retry Analyzer

Automatically retries failed test cases.

## DataProvider

Supports multiple test data combinations.

## BaseTest

Handles browser setup and teardown.

## Page Objects

Reusable web element handling using POM.

---

# Cross Browser Testing

Supported Browsers:

* Chrome
* Edge

---

# Parallel Execution

Framework supports parallel execution using TestNG suite configuration.

---

# Reports

Execution reports are generated using Extent Reports.

Report Location:

```text
/reports/index.html
```

---

# Run Project

## Run Using TestNG

Right Click:

```text
testng.xml
→ Run As
→ TestNG Suite
```

---

## Run Using Maven

```bash
mvn test
```

---

# GitHub Actions Support

Framework supports automated execution using GitHub Actions CI/CD pipeline.

---

# Jenkins Support

Framework supports Jenkins integration for continuous testing.

---

# Future Enhancements

* API Automation Integration
* Database Validation
* Allure Reporting
* Cloud Execution

---

# Author

Bhagya Shastrakar

Automation Test Engineer | Selenium | TestNG | Java | API Testing
