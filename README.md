# API Test Suite (Java, TestNG, REST Assured)

Automated REST API test suite for the public JSONPlaceholder API, run locally,
in Docker, and in CI with GitHub Actions.

![API Tests](https://github.com/<your-username>/api-test-suite/actions/workflows/ci.yml/badge.svg)

## Tech stack
Java 17, Maven, TestNG, REST Assured, Docker, GitHub Actions

## What is tested
- Status code and response body validation (GET)
- Resource creation (POST returns 201 and echoes data)
- Edge case: missing resource returns 404
- Data-driven tests using TestNG `@DataProvider`

## Run locally
    mvn test

## Run in Docker
    docker build -t api-test-suite .
    docker run --rm api-test-suite

## CI
Tests run automatically on every push and pull request to `main`
(see `.github/workflows/ci.yml`). Test reports are uploaded as build artifacts.

## Project structure
    api-test-suite/
    ├── pom.xml
    ├── testng.xml
    ├── Dockerfile
    ├── .github/workflows/ci.yml
    └── src/test/java/api/PostsApiTest.java
