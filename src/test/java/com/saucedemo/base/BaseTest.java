package com.saucedemo.base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {

    public WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;
    public static Properties prop = new Properties();

    @BeforeSuite
    public void loadConfig() throws Exception {

        // Load config.properties
        FileInputStream fis = new FileInputStream(
            "C:\\Users\\adars\\eclipse-workspace\\" +
            "SauceDemoAutomation\\src\\test\\" +
            "resources\\config.properties");

        prop.load(fis);
        fis.close();
        System.out.println("Config loaded! URL = "
            + prop.getProperty("url"));

        // Setup Extent Report
        ExtentSparkReporter spark = new ExtentSparkReporter(
            "C:\\Users\\adars\\eclipse-workspace\\" +
            "SauceDemoAutomation\\reports\\" +
            "ExtentReport.html");

        spark.config().setReportName("SauceDemo Report");
        spark.config().setDocumentTitle("Test Results");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Your Name");

        System.out.println("Setup complete! Tests starting...");
    }

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(10));
        driver.get(prop.getProperty("url"));
        System.out.println("Browser opened: "
            + prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }

    @AfterSuite
    public void flushReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report saved!");
        }
    }
}