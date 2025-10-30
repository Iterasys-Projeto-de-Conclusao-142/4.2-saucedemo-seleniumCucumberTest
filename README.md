# Saucedemo Cucumber - Simple E2E Tests

Automated UI tests for https://www.saucedemo.com/ using Java, Selenium WebDriver, Cucumber and JUnit 4.

## Requirements
- JDK 25
- Maven (`mvn` in PATH)
- Google Chrome installed (WebDriverManager will download ChromeDriver)

## Run
Open a terminal at the project root and run:
```
mvn clean test
```

## Project Structure (important files)
- `src/test/resources/features/SelecionarProdutos.feature`
- `src/test/java/steps/SelecionarProdutos.java`
- `src/test/java/runner/RunCucumberTest.java`
- `pom.xml`

### Test credentials used
- user: `standard_user`
- password: `secret_sauce`


> [!NOTE]
> Attempted JUnit 5 but experienced integration conflicts with Cucumber, so this project uses JUnit 4.


This project is for learning purposes.