# E-Commerce Web Application Automation Framework

##  Project Overview

This project is an E-Commerce Web Application Automation Framework developed using **Java, Selenium WebDriver, TestNG and Maven**.

The framework automates important e-commerce application workflows, including user login, adding products to the shopping cart and checkout functionality.

The project demonstrates the implementation of automated UI testing, reusable test execution components and HTML test reporting using Extent Reports.

##  Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver 4.35.0 | Browser automation |
| TestNG 7.7.1 | Test execution and assertions |
| Maven | Dependency management and build |
| Extent Reports 5.0.9 | Test execution reporting |
| Eclipse IDE | Development environment |

##  Key Features

- **Login Automation:** Automates user login scenarios.
- **Add to Cart:** Automates adding products to the shopping cart.
- **Checkout Automation:** Covers checkout-related test scenarios.
- **TestNG Integration:** Organizes and executes test cases using TestNG.
- **Extent Reports:** Generates execution reports using Extent Reports.
- **TestNG Listeners:** Integrates listeners for test execution reporting.
- **Maven Integration:** Manages project dependencies.

##  Project Structure

```text
ECommerce-Web-Automation-n-/
│
├── src/
│   ├── main/
│   └── test/
│       └── java/
│           └── com/
│               ├── tests/
│               │   ├── LoginTest.java
│               │   ├── AddToCartTest.java
│               │   └── CheckOutTest.java
│               │
│               └── listeners/
│                   └── ExtentTestNGListener.java
│
├── Reports/
│
├── screenshots/
│
├── test-output/
│
├── pom.xml
│
└── testng.xml
```

*Note: The package-level structure above illustrates the test and listener classes referenced by the TestNG suite. Adjust it if your actual source folder layout differs.*

##  Prerequisites

Before running the project, ensure the following are installed:

- Java JDK
- Eclipse IDE or another Java IDE
- Apache Maven
- Google Chrome browser

##  How to Execute the Tests

**Step 1: Clone the repository**

```bash
git clone https://github.com/HarshiniDiwakar/ECommerce-Web-Automation-n-.git
```

**Step 2: Import the project into Eclipse**

1. Open Eclipse IDE.
2. Navigate to File → Import.
3. Select Existing Maven Projects.
4. Browse and select the cloned project folder.
5. Click Finish.

**Step 3: Update Maven dependencies**

Right-click the project → Maven → Update Project.

**Step 4: Execute the TestNG suite**

1. Locate `testng.xml` in the project.
2. Right-click the file.
3. Select Run As → TestNG Suite.

**Step 5: Review execution results**

Check the generated TestNG output and Extent Reports produced by the configured reporting listener.

## Test Scenarios

| Module | Test Coverage |
|---|---|
| Login | Login test scenarios |
| Shopping Cart | Add-to-cart test scenarios |
| Checkout | Checkout test scenarios |

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing Selenium automation scripts using Java.
- Organizing automated test cases using TestNG.
- Managing dependencies using Maven.
- Executing test suites through TestNG XML.
- Integrating Extent Reports with TestNG listeners.
- Automating important e-commerce application workflows.

##  Author

**Harshini Diwakar**

QA Engineer | Manual & Automation Testing

- GitHub: [HarshiniDiwakar](https://github.com/HarshiniDiwakar)
- LinkedIn: [Harshini Diwakar](https://www.linkedin.com/in/harshini-diwakar-059727201/)

---

⭐ If you find this project useful, feel free to explore the repository!
