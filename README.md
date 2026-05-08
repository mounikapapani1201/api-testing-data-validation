# API Testing & Data Validation Suite

![Java](https://img.shields.io/badge/Java-11+-blue.svg)
![RestAssured](https://img.shields.io/badge/RestAssured-5.3.1-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.8.1-orange.svg)

Comprehensive REST API testing and database validation framework using RestAssured and TestNG.

## 🎯 Features

- ✅ **REST API Testing** - GET, POST, PUT, PATCH, DELETE operations
- ✅ **Fluent API Builder** - Request builder pattern for clean code
- ✅ **Response Assertions** - Hamcrest matchers for validation
- ✅ **Data-Driven Testing** - JSON test data
- ✅ **Comprehensive Logging** - Log4j integration
- ✅ **CI/CD Ready** - GitHub Actions integration

## 🏗️ Project Structure

```
api-testing-data-validation/
├── src/
│   ├── main/java/com/qa/api/helpers/
│   │   └── APIRequestHelper.java
│   └── test/java/com/qa/api/tests/
│       └── PetStoreAPITests.java
├── pom.xml
├── testng.xml
└── README.md
```

## 🚀 Quick Start

```bash
# Clone repository
git clone https://github.com/mounikapapani1201/api-testing-data-validation.git
cd api-testing-data-validation

# Install dependencies
mvn clean install

# Run tests
mvn clean test

# Run specific test class
mvn test -Dtest=PetStoreAPITests
```

## 📝 API Testing Examples

### GET Request
```java
Response response = apiHelper
    .newRequest()
    .addPathParam("petId", "1")
    .get("/pet/{petId}");

response.then()
    .statusCode(200)
    .body("id", notNullValue());
```

### POST Request
```java
String payload = "{\"name\": \"Doggie\", \"status\": \"available\"}";

Response response = apiHelper
    .newRequest()
    .setBody(payload)
    .post("/pet");
```

## 📊 Test Coverage

- 8 comprehensive API test methods
- PetStore REST API testing
- Response validation
- Error handling

## 🛠️ Technologies

- Java 11+
- REST-Assured 5.3
- TestNG 7.8
- Maven
- Log4j
- Hamcrest Matchers

## 📄 License

MIT License

## 👤 Author

Mounika Papani  
Senior QA Automation Engineer

---

**⭐ Star this repository if helpful!**
