# SauceDemo UI Automation (Java + Selenium + Cucumber)

Demo automation framework for https://www.saucedemo.com using:
- Java
- Selenium 4
- Cucumber
- JUnit 5 (JUnit Platform)
- Maven
- WebDriverManager
- (Examples) Rest Assured

## Prerequisites
- JDK 17+ (recommended)
- Maven 3.9+
- Chrome / Firefox / Edge installed

## Project structure
- `src/test/java/.../pages` - Page Objects (POM)
- `src/test/java/.../steps` - Cucumber step definitions
- `src/test/java/.../hooks` - Cucumber hooks (driver lifecycle, screenshots)
- `src/test/java/.../utils` - DriverFactory, waits, config utilities
- `src/test/resources/features` - Feature files

## Run tests

### Default (Chrome, headed)
```bash
mvn clean test

Run with tags
mvn -D"cucumber.filter.tags=@smoke and not @known_bug" test

Firefox compatibility
mvn -Dbrowser=firefox -D"cucumber.filter.tags=@compatibility" test

Edge compatibility
mvn -Dbrowser=edge -D"cucumber.filter.tags=@compatibility" test

Headless
mvn -Dheadless=true test