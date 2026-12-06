# First Java CRUD REST

**Denys Pavlenko · Student ID 79787**  
Repository: https://github.com/79787/First-Java-CRUD-REST  
Statistics contributor student ID: **79792**

Java 21, Spring Boot 3.5.8, Spring Web, Bean Validation, Spring Data JPA and an embedded persistent H2 database. The GUI and REST API operate on the same customer records.

## Run

Install JDK21. From the directory containing pom.xml:

```sh
sh mvnw spring-boot:run
```

Windows: `mvnw.cmd spring-boot:run`. The Maven Wrapper downloads Maven and dependencies on the first run. Open http://localhost:8080/. Stop with Ctrl+C. If the application is already running on port8080, stop that instance before launching another.

Build and run an executable JAR:

```sh
sh mvnw clean package
java -jar target/customer-manager-rest-1.0.0.jar
```

## Architecture and data

- CustomerController: HTTP routes and status codes.
- CustomerService: shared operations and transactions.
- CustomerRepository: JPA database access and name filtering.
- Customer: entity with generated ID, firstName, lastName and email.
- CustomerRequest: validation of required names and a valid email address.
- ApiExceptionHandler: JSON errors for invalid input and missing records.
- InfoController: studentId, applicationName, version; no authentication required.
- CustomerStatisticsController: live database count and contributorStudentId79792.
- static/index.html and app.js: browser interface calling the same API.

The H2 file is created at ./data/customers.mv.db relative to the application's working directory. Reusing the same directory preserves records across restarts. The database is excluded from Git. No external database setup or passwords are required. The server binds to127.0.0.1 for a local demonstration.

## API endpoints

| Method | Endpoint | Success |
| --- | --- | --- |
| GET | /api/customers | 200, all customers |
| GET | /api/customers/{id} | 200, one customer |
| GET | /api/customers?name=John | 200, case-insensitive partial match on first or last name |
| POST | /api/customers | 201, new customer and Location header |
| PUT | /api/customers/{id} | 200, updated customer |
| DELETE | /api/customers/{id} | 204, no response body |
| GET | /api/info | 200, application metadata |
| GET | /api/customers/statistics | 200, dynamic totalCustomers and contributorStudentId |

Missing records return404 on GET, PUT and DELETE. Invalid JSON, missing/blank required fields, invalid email and nonnumeric IDs return400. An unmatched name returns an empty array. An empty name filter returns all records. PUT replaces all three customer fields.

## Example API requests

```sh
curl -i http://localhost:8080/api/info
curl -i http://localhost:8080/api/customers
curl -i -X POST http://localhost:8080/api/customers -H 'Content-Type: application/json' -d '{"firstName":"John","lastName":"Smith","email":"john@example.com"}'
```

Replace ACTUAL_ID below with the ID returned by POST:

```sh
curl -i http://localhost:8080/api/customers/ACTUAL_ID
curl -i 'http://localhost:8080/api/customers?name=John'
curl -i -X PUT http://localhost:8080/api/customers/ACTUAL_ID -H 'Content-Type: application/json' -d '{"firstName":"John","lastName":"Brown","email":"john.brown@example.com"}'
curl -i http://localhost:8080/api/customers/statistics
curl -i -X DELETE http://localhost:8080/api/customers/ACTUAL_ID
curl -i http://localhost:8080/api/customers/ACTUAL_ID
```

The last GET returns404 after deletion. To demonstrate400:

```sh
curl -i -X POST http://localhost:8080/api/customers -H 'Content-Type: application/json' -d '{"firstName":"","lastName":"Smith","email":"bad"}'
```

## Tests and screenshots

Run `sh mvnw clean test`. Six integration tests verify CRUD with actual returned IDs, filtering, validation, malformed JSON,200/201/204/400/404, public info/GUI and a statistics count that changes after creation and deletion.

Open http://localhost:8080/api-client.html and click **Run full verification** to execute10 real HTTP checks. The verification creates one temporary record and removes it. Select a request to see its input, URL, timestamp, status and JSON response. Customer data is stored in H2; only the request report is kept in browser sessionStorage.

Screenshots are in doc/: application running locally, GET, POST, PUT, DELETE, filtering,400/404 errors, info and statistics. See doc/README.md for the evidence index.

## Collaboration

Partner: https://github.com/79792/First-Java-CRUD-REST

Paste the actual merged PR links before submission:

- Incoming PR79792 →79787: **ADD_REAL_MERGED_PR_URL**
- Outgoing PR79787 →79792: **ADD_REAL_MERGED_PR_URL**

These slots do not claim that PRs were created or merged. The actual history must show the two participants' contributions and review.

## Submission

Upload the project contents, including doc, to the public repository. Do not upload target or data. After adding both real merged PR links, submit only https://github.com/79787/First-Java-CRUD-REST via Online text submission in Platon.

## Official references

- https://spring.io/guides/gs/rest-service
- https://spring.io/guides/gs/accessing-data-jpa
- https://spring.io/guides/gs/validating-form-input
