# Backend E2E Test Framework
A clean, maintainable end‑to‑end test automation suite for the Newton‑Capital/qa-homework backend service. Built with industry‑standard tools, it demonstrates robust session handling, dynamic test data generation, and seamless CI/CD integration.

## Technologies Used

- Java 11
- Maven 
- JUnit 5
- RestAssured
- AssertJ 
- JavaFaker 
- GitHub Actions 
- Docker & Docker Compose (for CI)


## Setup & Configuration
#### Clone this repository
```bash 
git clone git@github.com:Sylvestre01/Backend-E2E-Test-Framework.git
cd qa-test-framework
```

#### Configure the environment 
```bash 
base.url=http://localhost:8080
test.user.password=P@ssw0rd123
test.transaction.transactionType=FUNDING
test.transaction.currency=EUR
test.transaction.amount=25.50
test.transaction.accountNumber=ACC123
```

### Install dependencies
```bash 
mvn clean compile
```

## Running the Backend
You need the backend service up before running tests. Two options:

### Using Docker (recommended for CI)
```bash 
git clone https://github.com/Newton-Capital/qa-homework.git
cd qa-homework
docker compose up --build -d
```
The API will be available at http://localhost:8080.
Check Swagger UI: http://localhost:8080/swagger-ui/index.html

### Run locally (IDE)
Open the qa-homework project in IntelliJ and run HomeworkApplication.java.

## Running the Tests
Once the backend is running, execute:
```bash 
mvn clean test
```

The test will:

✅ Register a new user with a unique email

✅ Submit personal data

✅ Add funds (€25.50)

✅ Verify the updated balance

✅ (Optional) Check the payments history

All assertions validate HTTP status 200 and the correct balance.

## Continuous Integration
A GitHub Actions workflow (.github/workflows/ci.yml) automatically:

- Starts the backend using Docker Compose
- Waits for it to be ready
- Runs the full test suite
- Cleans up the backend (even on failure)
- It triggers on every push or pull request to main/master.
- Check the Actions tab of your repository for live runs.

## Key Assumptions & Design Choices
- API contracts are based on the provided Swagger documentation.
- Session management: JSESSIONID cookie is extracted after sign‑up and reused for all subsequent requests.
- Test data:
  - Email is generated uniquely. 
  - Names, personal IDs, and investor IDs are generated with JavaFaker for realism. 
  - Static values (currency, amount) are externalised in config.properties.
- Response handling: The /api/balance endpoint returns a plain number; we use a delegating @JsonCreator to deserialise it directly.
- Content‑Type workaround: The backend responds with text/plain even for JSON; RestAssured is configured to parse it as JSON.


## Authors
| 👤 Name        | Github                                         | LinkedIn                                                   |
|----------------|------------------------------------------------|------------------------------------------------------------|
| Sylvester Udoh | [@Sylvestre01](https://github.com/Sylvestre01) |[@SylvesterUdoh](https://www.linkedin.com/in/sylvester-udoh/) |

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!

Feel free to check the [issues page](https://github.com/Sylvestre01/Activity-API-Test-RestAssured/issues).

## Show your support
Give a ⭐️ if you like this project!

## Acknowledgments
- [RestAssured](https://rest-assured.io/)
- [GitHub CI/CD](https://docs.github.com/ee/ci/)
- [Docker](https://www.docker.com/)
- [Java](https://www.java.com/en/)
- [Junit](https://junit.org/)
- [Maven](https://maven.apache.org/)



