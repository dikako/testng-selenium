package dibimbing.core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener extends BaseTest implements ITestListener {
  private static final Logger log = LogManager.getLogger(TestListener.class);
  private static ExtentReports extentReports;
  private static ThreadLocal<ExtentTest> testThreadLocal = new ThreadLocal<>();

  @Override
  public synchronized void onStart(ITestContext context) {
    if (extentReports != null) return;

    ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/extent-report.html");
    reporter.config().setReportName("Automation Test Report");
    reporter.config().setDocumentTitle("Extent Report");

    extentReports = new ExtentReports();
    extentReports.attachReporter(reporter);
  }

  @Override
  public void onTestStart(ITestResult result) {
    ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
    testThreadLocal.set(test);
  }

  @Override
  public void onTestSuccess(ITestResult result) {
    testThreadLocal.get().pass("Test passed");
  }

  public void onTestFailure(ITestResult result) {
    String resultName = result.getName();
    log.error("Test failed: {}", resultName);

    WebDriver driver = DriverManager.getDriver();

    String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/"; // -> /Users/dika/Documents/me/learn/testng-selenium/reports/screenshots/
    File directory = new File(screenshotDir);
    if (!directory.exists()) {
      directory.mkdir();
    }

    String screenshotPath = screenshotDir + resultName + ".png";
    String relativePath = "screenshots/" + resultName + ".png";

    if (driver != null) {
      File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

      try {
        FileUtils.copyFile(file, new File(screenshotPath));
        testThreadLocal.get().fail("Test failed: " + result.getThrowable())
          .addScreenCaptureFromPath(relativePath);
      } catch (IOException e) {
        log.error("Failed to copy screenshot {}", e.getMessage());
        throw new RuntimeException(e);
      }
    } else {
      testThreadLocal.get().fail("Test failed: " + result.getThrowable());
    }
  }

  @Override
  public void onTestSkipped(ITestResult result) {
    testThreadLocal.get().skip("Test skipped");
  }

  @Override
  public void onFinish(ITestContext context) {
    extentReports.flush();
  }
}
