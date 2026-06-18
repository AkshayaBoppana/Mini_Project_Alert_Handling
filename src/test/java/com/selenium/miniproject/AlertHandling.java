package com.selenium.miniproject;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class AlertHandling {

    private WebDriver driver;     //controls browser
    private WebDriverWait wait;   //handles explicit waits
    private SoftAssert softAssert = new SoftAssert();// allows multiple checks without stopping test
    private String currentBrowser;//stores browser name passed via TestNG

    // Configuration
    private final String baseUrl = "http://demo.automationtesting.in/Alerts.html";


    // SETUP

    @Parameters("browser")
    @BeforeClass(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        this.currentBrowser = browser;
        System.out.println("===== Test Setup Started for Browser: " + currentBrowser.toUpperCase() + " =====");
     //browser intialization
        try{
            if (currentBrowser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else  if (currentBrowser.equalsIgnoreCase("chrome")){
                driver = new ChromeDriver();
            }
            else if(currentBrowser.equalsIgnoreCase("firefox")){
                driver = new FirefoxDriver();
            }
            else {
                throw new RuntimeException("unsupported browser");
            }
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        //browser setup
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(baseUrl);

        System.out.println("===== Test Setup Completed =====");
    }

    //Executes all soft assertions after each test
    @AfterMethod(alwaysRun = true)
    public void assertAllSoftly(){
        softAssert.assertAll();
    }


    // TESTS
    @AfterMethod(alwaysRun = true)
    public void afterTest(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            takeScreenshot("FAIL_" + result.getName());
        }

    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        System.out.println("===== Cleanup =====");
        if (driver != null) {
            driver.quit();
        }
    }


    @Test(priority = 1)
    public void verifyPageLoadedTest() {
        System.out.println("TC-00: Verify Page Loaded and Navigate");

        takeScreenshot("Step1_PageLoaded");

        // Navigate to Alerts Page
        Actions actions = new Actions(driver);
        WebElement switchToElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("SwitchTo")));
        actions.moveToElement(switchToElement).perform();

        clickElement(By.linkText("Alerts"));
        takeScreenshot("Step2_AlertsPageOpened");

        // 1. Verify URL
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        softAssert.assertTrue(currentUrl.contains("Alerts.html"), "URL does not contain expected path");

        // 2. Verify Page Title
        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);
        softAssert.assertTrue(pageTitle.contains("Alerts"), "Page title does not match");

        // 3. Verify a key element is displayed
        WebElement mainContainer = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//div[@class='tabpane pullleft'] | //h1")));
        softAssert.assertTrue(mainContainer.isDisplayed(), "Main page content is not visible");

        takeScreenshot("TC00_PageLoadedVerification");
        System.out.println("TC-00 Completed");
    }

    @Test(priority = 2)
    public void alertWithOkTest() {
        System.out.println("TC-01: Alert with OK");

        clickElement(By.linkText("Alert with OK"));
        clickElement(By.cssSelector("button[onclick='alertbox()']"));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert Text: " + alert.getText());

        softAssert.assertTrue(alert.getText().contains("I am an alert box"), "Alert text mismatch");
        alert.accept();

        takeScreenshot("TC01_AfterAlertClosed");
        System.out.println("TC-01 Completed");
    }

    @Test(priority = 3)
    public void alertWithOkAndCancelTest() {
        System.out.println("TC-02: Alert with OK & Cancel");

        clickElement(By.linkText("Alert with OK & Cancel"));
        clickElement(By.cssSelector("button[onclick='confirmbox()']"));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();

        takeScreenshot("TC02_AfterCancel");

        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo"))).getText();
        System.out.println("Confirm Message: " + message);

        softAssert.assertTrue(message.contains("Cancel"), "Cancel action not reflected");
        System.out.println("TC-02 Completed");
    }

    @Test(priority = 4)
    public void alertWithTextboxTest() {
        System.out.println("TC-03: Alert with Textbox");

        clickElement(By.linkText("Alert with Textbox"));
        clickElement(By.cssSelector("button[onclick='promptbox()']"));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Akshaya");
        alert.accept();

        takeScreenshot("TC03_AfterPrompt");

        String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))).getText();
        System.out.println("Prompt Message: " + msg);

        softAssert.assertTrue(msg.contains("Akshaya"), "Entered name not displayed");
        System.out.println("TC-03 Completed");
    }

    // UTILITIES


    private void clickElement(By locator) {

        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void takeScreenshot(String baseName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            File dest = new File("screenshots/" + currentBrowser + "_" + baseName + "_" + timestamp + ".png");

            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }






}