package com.redzone.ui.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static ExtentReports extent;
    protected ExtentTest test;

    protected final String BASE_URL = "http://localhost:8080";
    protected final String ADMIN_USER = "admin";
    protected final String ADMIN_PASS = "123456";
    protected final String MEMBER_USER = "member1";
    protected final String MEMBER_PASS = "123456";

    @BeforeSuite(alwaysRun = true)
    public void initReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        spark.config().setReportName("RedZoneSystem Automation Report");
        spark.config().setDocumentTitle("RedZone Test Results");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        ChromeOptions options = new ChromeOptions();
        if ("true".equals(System.getenv("CI"))) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            String imgPath = captureScreenshot(result.getMethod().getMethodName());
            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                test.pass("Test passed", MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());
            } else {
                test.skip("Test skipped");
            }
        } catch (Exception ignored) {
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    @AfterSuite(alwaysRun = true)
    public void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    private String captureScreenshot(String name) throws Exception {
        Files.createDirectories(Paths.get("test-output/screenshots"));
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String relativePath = "screenshots/" + name + "_" + System.currentTimeMillis() + ".png";
        Files.copy(src.toPath(), Paths.get("test-output", relativePath), StandardCopyOption.REPLACE_EXISTING);
        return relativePath;
    }
}