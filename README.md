# Simple HTTP API

A Java-based web service implementing a **conditional greeting endpoint**. This project was built using **Java 21**, **Spring Boot 3**, and **Maven**, following clean architecture principles and idiomatic Java best practices.

---

## Objective

This project exposes a simple HTTP API endpoint that accepts a query parameter (`name`) and returns a greeting if the input is valid.

### Validation Rules

* If the `name` starts with a letter between **A–M** (case-insensitive), the API returns a greeting.
* If the `name` starts with a letter between **N–Z**, a number, special character, or is missing, the API returns an error.

---

## Tech Stack

* **Java 21**
* **Spring Boot 3**
* **Maven**
* **JUnit 5**
* **Spring MockMvc**

---

## Project Structure

```plaintext
src/
├── main/
│   ├── java/
│   │   └── com/typeb_digital/hello_api/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── util/
│   │       └── HelloApiApplication.java
│   └── resources/
└── test/
    └── java/
        └── com/typeb_digital/hello_api/
            └── controller/
```

---

## Prerequisites

Before running this project, make sure you have:

* **Java 21** (JDK 21 or higher)
* **Maven 3.8+**
* An IDE such as **IntelliJ IDEA** (optional)

---

## How to Run the Application

### Method 1: Using Maven

Clone the repository:

```bash
git clone https://github.com/AshanSandeep06/simple-http-api-assessment.git
cd simple-http-api-assessment
```

Run the application:

```bash
mvn spring-boot:run
```

Once started, the server will be available at:

```plaintext
http://localhost:8080
```

---

### Method 2: Using IntelliJ IDEA

1. Open **IntelliJ IDEA**
2. Select **File → Open**
3. Choose the project root directory
4. Wait for IntelliJ to index the project and download dependencies
5. Navigate to:

```plaintext
src/main/java/com/typeb_digital/hello_api/HelloApiApplication.java
```

6. Click the **Run (▶)** button next to the `main()` method

The application will start on port **8080**.

---

## API Endpoint

### GET `/hello-world`

#### Request Parameters

| Parameter | Type   | Required | Description                |
| --------- | ------ | -------- | -------------------------- |
| name      | String | Yes      | Name to validate and greet |

---

## Example Requests

### 1. Valid Request (Starts with A–M)

**Request**

```http
GET http://localhost:8080/hello-world?name=alice
```

**Response (200 OK)**

```json
{
  "message": "Hello Alice"
}
```

---

### 2. Invalid Request (Starts with N–Z)

**Request**

```http
GET http://localhost:8080/hello-world?name=zack
```

**Response (400 Bad Request)**

```json
{
  "error": "Invalid Input"
}
```

---

### 3. Edge Case: Numbers or Special Characters

**Request**

```http
GET http://localhost:8080/hello-world?name=123bob
```

**Response (400 Bad Request)**

```json
{
  "error": "Invalid Input"
}
```

---

### 4. Missing Parameter

**Request**

```http
GET http://localhost:8080/hello-world
```

**Response (400 Bad Request)**

```json
{
  "error": "Invalid Input"
}
```

---

## Testing the API

You can test the API using tools like:

* Postman
* cURL
* Browser (for quick GET requests)

### Example cURL

```bash
curl "http://localhost:8080/hello-world?name=alice"
```

---

## Running Tests

The project includes a full suite of unit tests covering:

* Valid inputs
* Invalid inputs
* Missing parameters
* Edge cases

Run all tests with:

```bash
mvn test
```

Maven will compile the project, execute all test cases, and display the results.

You can also run tests directly in IntelliJ IDEA by clicking the **Run (▶)** button next to the test class.

---

## Assumptions Made

### 1. Name Formatting (Title Case)

The API converts valid names into **Title Case**.

Example:

```plaintext
alice → Alice
aLiCe → Alice
```

---

### 2. Special Characters & Numbers

Inputs starting with:

* Numbers
* Symbols
* Special characters

are treated as invalid.

Examples:

```plaintext
123bob
@alice
#john
```

Response:

```json
{
  "error": "Invalid Input"
}
```

---

### 3. Whitespace Handling

Leading and trailing spaces are automatically trimmed.

Example:

```plaintext
"name=   alice   " → "Alice"
```

---

## Build the Project

To package the application:

```bash
mvn clean package
```

This generates a `.jar` file inside:

```plaintext
target/
```

Run the packaged JAR:

```bash
java -jar target/hello-api-0.0.1-SNAPSHOT.jar
```

---

## Author

**Ashan Sandeep**
Java Backend Developer
Java Version: 21
