# Loan Application Management API

A Spring Boot REST API to create, view, and update loan applications.

Created during **Capgemini training on 28th March**.

## Tech Stack

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 / PostgreSQL
- Maven

## Endpoints

- `POST /loans`
- `GET /loans`
- `GET /loans/{id}`
- `PUT /loans/{id}/status`

## Run

```bash
./mvnw spring-boot:run
```

## Postman Output

![Postman Output 1](PostmanScreenshots/image1.png)
![Postman Output 2](PostmanScreenshots/image2.png)
![Postman Output 3](PostmanScreenshots/image3.png)
![Postman Output 4](PostmanScreenshots/image4.png)
![Postman Output 5](PostmanScreenshots/image5.png)

## Security

Sensitive files are excluded through `.gitignore` (for example: `application.properties`, `.env`, and key/certificate files).
