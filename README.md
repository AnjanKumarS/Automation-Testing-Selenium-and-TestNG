# Finance Portal Testing

A comprehensive Selenium WebDriver and TestNG automation testing framework for the Finance Portal application.

## 🚀 Project Overview

This project contains automated tests for a Finance Portal web application, covering various functionalities including:
- User Authentication (Login/Logout)
- Dashboard Navigation
- Expense Management
- Budget Validation
- Bills Management
- Investments
- Registration
- Navigation Testing

## 📋 Prerequisites

Before running the tests, ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.6+**
- **Chrome Browser** (latest version)
- **Finance Portal Application** running on `http://127.0.0.1:5002`

## 🏗️ Project Structure

```
FinancePortalTesting/
├── src/
│   ├── main/java/
│   │   ├── config/
│   │   │   └── DriverManager.java
│   │   └── ChromeSanityCheck.java
│   └── test/java/
│       ├── base/
│       │   └── BaseTest.java
│       ├── pages/
│       │   ├── LoginPage.java
│       │   ├── DashboardPage.java
│       │   ├── ExpensePage.java
│       │   ├── BudgetPage.java
│       │   ├── BillsPage.java
│       │   ├── InvestmentsPage.java
│       │   ├── RegistrationPage.java
│       │   └── CommonMethods.java
│       └── tests/
│           ├── LoginTest.java
│           ├── DashboardTest.java
│           ├── AddExpenseTest.java
│           ├── DeleteExpenseTest.java
│           ├── BudgetValidationTest.java
│           ├── BillsTest.java
│           ├── InvestmentsTest.java
│           ├── RegistrationTest.java
│           ├── NavigationTest.java
│           ├── LogoutTest.java
│           └── SanityTest.java
├── testng.xml
├── pom.xml
└── README.md
```

## 🎯 Test Categories

The tests are organized into the following groups:

- **login** - Authentication tests
- **dashboard** - Dashboard functionality tests
- **expense** - Expense management tests
- **budget** - Budget validation tests
- **bills** - Bills management tests
- **investments** - Investment functionality tests
- **registration** - User registration tests
- **navigation** - Navigation and routing tests

## 🚀 Running Tests

### 1. Run All Tests

To execute all tests in the project:

```bash
# Navigate to project directory
cd FinancePortalTesting

# Run all tests using Maven
mvn clean test

# Alternative: Run with TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

### 2. Run Specific Test Classes

#### Login Tests
```bash
# Run only login tests
mvn test -Dtest=LoginTest

# Run login tests with group
mvn test -Dgroups=login
```

#### Dashboard Tests
```bash
# Run only dashboard tests
mvn test -Dtest=DashboardTest

# Run dashboard tests with group
mvn test -Dgroups=dashboard
```

#### Expense Tests
```bash
# Run only expense tests
mvn test -Dtest=AddExpenseTest

# Run all expense-related tests
mvn test -Dgroups=expense
```

#### Budget Tests
```bash
# Run only budget validation tests
mvn test -Dtest=BudgetValidationTest

# Run budget tests with group
mvn test -Dgroups=budget
```

#### Bills Tests
```bash
# Run only bills tests
mvn test -Dtest=BillsTest

# Run bills tests with group
mvn test -Dgroups=bills
```

#### Investments Tests
```bash
# Run only investments tests
mvn test -Dtest=InvestmentsTest

# Run investments tests with group
mvn test -Dgroups=investments
```

#### Registration Tests
```bash
# Run only registration tests
mvn test -Dtest=RegistrationTest

# Run registration tests with group
mvn test -Dgroups=registration
```

#### Navigation Tests
```bash
# Run only navigation tests
mvn test -Dtest=NavigationTest

# Run navigation tests with group
mvn test -Dgroups=navigation
```

#### Logout Tests
```bash
# Run only logout tests
mvn test -Dtest=LogoutTest
```

#### Sanity Tests
```bash
# Run only sanity tests
mvn test -Dtest=SanityTest
```

### 3. Run Tests with Specific Parameters

#### Run Tests in Parallel
```bash
# Run tests in parallel (modify testng.xml first)
mvn test -Dparallel=true
```

#### Run Tests with Specific Browser
```bash
# The project is configured for Chrome by default
# To run with different browser, modify BaseTest.java
```

#### Run Tests with Custom Test Data
```bash
# Tests use hardcoded test data by default
# To use custom data, modify the test classes
```

## 📊 Test Reports

After running tests, you can find the reports in:

- **TestNG Reports**: `target/surefire-reports/`
- **HTML Reports**: `target/surefire-reports/index.html`
- **XML Reports**: `target/surefire-reports/testng-results.xml`

### View Reports
```bash
# Open the HTML report in browser
start target/surefire-reports/index.html
```

## 🔧 Configuration

### Test Configuration

The main configuration files are:

1. **`testng.xml`** - Test suite configuration
2. **`pom.xml`** - Maven dependencies and plugins
3. **`BaseTest.java`** - Base test configuration

### Environment Setup

1. **Application URL**: `http://127.0.0.1:5002`
2. **Test Credentials**: 
   - Email: `anjan@gmail.com`
   - Password: `Anjan@2310`

### Browser Configuration

The project is configured to use Chrome browser by default. To change the browser:

1. Modify `BaseTest.java`
2. Update WebDriver initialization
3. Add corresponding WebDriverManager dependency

## 🐛 Troubleshooting

### Common Issues

1. **ChromeDriver Issues**
   ```bash
   # Clear WebDriver cache
   mvn clean
   ```

2. **Test Failures**
   - Ensure the Finance Portal application is running
   - Check if the application URL is accessible
   - Verify test credentials are correct

3. **Maven Issues**
   ```bash
   # Clean and reinstall dependencies
   mvn clean install
   ```

### Debug Mode

To run tests in debug mode:

```bash
# Run with debug output
mvn test -X

# Run specific test with debug
mvn test -Dtest=LoginTest -X
```

## 📝 Test Descriptions

### LoginTest.java
- **TC001**: Valid login with correct credentials
- **TC002**: Invalid login with wrong password
- **TC003**: Empty credentials validation
- **TC004**: Server-side invalid login test

### DashboardTest.java
- **TC006**: Access dashboard after login
- **TC007**: Verify dashboard widgets loaded

### AddExpenseTest.java
- **TC008**: Add new expense with valid data
- **TC009**: Add invalid expense (empty fields)

### BudgetValidationTest.java
- Budget creation and validation tests

### BillsTest.java
- Bills management functionality tests

### InvestmentsTest.java
- Investment tracking and management tests

### RegistrationTest.java
- User registration functionality tests

### NavigationTest.java
- Navigation between different pages

### LogoutTest.java
- User logout functionality

### SanityTest.java
- **TC025**: Basic application sanity check

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Add your tests
4. Ensure all tests pass
5. Submit a pull request

## 📄 License

This project is for educational and testing purposes.

## 🆘 Support

For issues and questions:
1. Check the troubleshooting section
2. Review test logs in `target/surefire-reports/`
3. Ensure all prerequisites are met
4. Verify the application is running and accessible

---

**Note**: Make sure the Finance Portal application is running on `http://127.0.0.1:5002` before executing any tests.
