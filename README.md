# API Automation Testing 

This repository contains a suite of automated API tests for the users resource. The tests are built using **Java**, **JUnit 5**, and **RestAssured**.

## 📋 Acceptance Criteria 
- **HTTP Status Code Verification**: Ensures GET requests return `200 OK`.
- **Response Header Verification**: Validates `Content-Type` is `application/json; charset=utf-8`.
- **Response Body Verification**: Confirms the resource returns an array of exactly **10 users**.
- **CRUD Operations**: Full suite of tests for POST, GET, PUT, and DELETE methods.
- **Parallel Execution**: Tests are designed to be stateless and thread-safe.

---

## 🛠 Tech Stack
* **Java 17** (Temurin)
* **Maven** (Dependency Management)
* **RestAssured** (API Testing Library)
* **JUnit 5** (Test Runner)
* **Hamcrest** (Assertion Matchers)

---
