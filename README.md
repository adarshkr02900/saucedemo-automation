# 🧪 SauceDemo Automation Framework

A complete End-to-End Selenium automation framework built for [SauceDemo](https://www.saucedemo.com) using Java, TestNG, and Page Object Model.

---

## 👨‍💻 Author
**Adarsh** — Automation Test Engineer

---

## 🛠️ Tech Stack

| Tool | Purpose |
|------|---------|
| Java 11 | Programming language |
| Selenium 4.18.1 | Browser automation |
| TestNG 7.9.0 | Test execution framework |
| Apache POI 5.2.3 | Excel data reading |
| Extent Reports 5.1.1 | HTML test reporting |
| Maven | Build & dependency management |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

---

## 📁 Project Structure

```
SauceDemoAutomation/
├── src/test/java/com/saucedemo/
│   ├── base/
│   │   └── BaseTest.java          # Browser setup, config, reports
│   ├── listeners/
│   │   └── TestListener.java      # Auto screenshot on failure
│   ├── pages/
│   │   ├── LoginPage.java         # Login page elements & actions
│   │   ├── ProductsPage.java      # Products page elements & actions
│   │   ├── CartPage.java          # Cart page elements & actions
│   │   └── CheckoutPage.java      # Checkout page elements & actions
│   ├── tests/
│   │   ├── LoginTest.java         # Data-driven login tests
│   │   └── CartAndCheckoutTest.java # E2E checkout test
│   └── utils/
│       └── ExcelUtil.java         # Excel data reader utility
├── src/test/resources/
│   └── config.properties          # Browser, URL, timeout config
├── testdata/
│   └── LoginData.xlsx             # Test data for login tests
├── reports/
│   └── ExtentReport.html          # Generated HTML test report
├── testng.xml                     # Suite configuration
└── pom.xml                        # Maven dependencies
```

---

## ✅ Test Cases Covered

| # | Test | Type |
|---|------|------|
| 1 | Valid login — standard_user | Positive |
| 2 | Locked out user login | Negative |
| 3 | Wrong password login | Negative |
| 4 | Add item to cart & verify badge count | Functional |
| 5 | Full E2E checkout — login to order confirmation | End-to-End |

---

## 🔑 Key Features

- ✅ **Page Object Model** with Page Factory — clean & maintainable code
- ✅ **Data Driven Testing** — login test reads 3 rows from Excel via Apache POI
- ✅ **Extent Reports** — rich HTML report generated after every run
- ✅ **Auto Screenshot on Failure** — captured as Base64 and embedded in report
- ✅ **ITestListener** — hooks into TestNG lifecycle for reporting
- ✅ **config.properties** — externalized config for easy environment switching
- ✅ **Prefix naming convention** — txt, btn, lbl, lnk for self-documenting code

---

## ▶️ How to Run

### Prerequisites
- Java 11+
- Maven
- Chrome browser
- Eclipse IDE

### Steps
```bash
# Clone the repository
git clone https://github.com/adarshkr02900/saucedemo-automation.git

# Open in Eclipse
File → Import → Existing Maven Project

# Run tests
Right click testng.xml → Run As → TestNG Suite
```

---

## 📊 Test Report

After execution, the HTML report is generated at:
```
reports/ExtentReport.html
```
Open in any browser to view pass/fail results with screenshots.

---

## 📋 Excel Test Data Structure

File: `testdata/LoginData.xlsx`

| Username | Password | Expected |
|----------|----------|----------|
| standard_user | secret_sauce | success |
| locked_out_user | secret_sauce | failure |
| standard_user | wrongpassword | failure |

---

## 🏗️ Framework Architecture

```
testng.xml
    ↓
TestListener (ITestListener)
    ↓
BaseTest (config + browser + reports)
    ↓
Test Classes (LoginTest, CartAndCheckoutTest)
    ↓
Page Classes (LoginPage, ProductsPage, CartPage, CheckoutPage)
    ↓
ExcelUtil (test data)
```

---

## 📞 Contact

**Adarsh**
GitHub: [@adarshkr02900](https://github.com/adarshkr02900)
