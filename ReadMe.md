Alert Handling Mini Project — Test Automation Suite
A complete Selenium + TestNG test automation suite built around a single test class (AlertHandling.java).
The framework demonstrates handling different types of alerts with best practices like reusable methods, waits, assertions, screenshots, and cross-browser testing.

Case Study
Alert Handling Automation — tested against:
http://demo.automationtesting.in/Alerts.html

Flow

1. Launch browser (Chrome / Edge / Firefox)

2. Navigate to Alerts page

3. Verify page load (URL, title, UI elements)

4. Perform alert handling scenarios:

5. Alert with OK

6. Alert with OK & Cancel

7. Alert with Textbox

8. Capture screenshots at key steps

9. Close the browser


Requirements Coverage

1. Maven Project
→ Defined in pom.xml

2. Proper Folder Structure
→ Code under:
src/test/java/com/selenium/miniproject/AlertHandling.java

3. TestNG Setup/Teardown
→ Implemented using: @BeforeClass,
@AfterClass,
@AfterMethod.

   
Exception Handling
→ Implemented using try/catch blocks

Different Locators
→ Used:

By.linkText,
By.cssSelector,
By.xpath,
By.id.


Screenshot Capture
→ Implemented using reusable takeScreenshot() method


End-to-End Execution
→ Covers full alert handling flow


Multiple Browser Execution
→ Parameterized using:
Java@Parameters("browser")Show more lines
Supports:

Chrome
Edge
Firefox



Assertions
→ Implemented using SoftAssert


User Guide
→ Documented in this README


Reusable Methods
→ Includes:



clickElement()
takeScreenshot()


Waits
→ Uses:


Implicit waits
Explicit waits (WebDriverWait)


📁 Project Structure
AlertHandling-mini-project/

├── pom.xml

├── testng.xml (optional)

├── README.md

├── screenshots/
│

└── src/

    └── test/

    └── java/com/selenium/miniproject/

    └── AlertHandling.java


Prerequisites Software

Java 8 or newer
Maven 3.6 or newer
IDE (Eclipse / IntelliJ)

Browsers
Install any of the following:

Chrome
Firefox
Edge

Selenium 4 automatically manages drivers.


How to Run

 Run All Tests
Shellmvn clean testShow more lines

 Run in Specific Browser
Use testng.xml:
XML<suite name="AlertSuite">    <test name="ChromeRun">        <parameter name="browser" value="chrome"/>        <classes>            <class name="com.selenium.miniproject.AlertHandling"/>        </classes>    </test></suite>Show more lines

 Run Parallel (Optional)
XML<suite name="AlertSuite" parallel="tests" thread-count="3">Show more lines

Run from IDE
Eclipse / IntelliJ:

Right-click testng.xml → Run as TestNG Suite

OR

Right-click test class → Run as TestNG Test


Test Cases

Test CaseDescriptionTC-00Verify page loaded and navigationTC-01Handle alert with OKTC-02Handle alert with OK & CancelTC-03Handle alert with Textbox

Outputs
Screenshots
Stored in:
/screenshots/

Example:
chrome_TC01_AfterAlertClosed_20260527_101500.png

Reports

TestNG HTML Report:

test-output/index.html


Maven Surefire Reports:

target/surefire-reports/


Troubleshooting
Element Not Found
Check correct link text
Java"Alert with OK & Cancel" ✅  "Alert with OK &amp; Cancel" ❌  Show more lines

Alert Not Handled
Always switch to alert:
Javadriver.switchTo().alert();Show more lines

Browser Not Launching
Check browser version compatibility

Screenshot Not Saving
Ensure screenshots/ folder exists and is writable

Best Practices Used

Explicit waits instead of hard waits
Reusable utility methods
Soft assertions
Cross-browser execution
Clean and modular code
Screenshot logging for debugging


Future Enhancements

Implement Page Object Model (POM)
Add Extent Reports / Allure Reports
Add logging (Log4j)
CI/CD integration
Parallel execution optimization


"# Mini_Project_Alert_Handling" 
