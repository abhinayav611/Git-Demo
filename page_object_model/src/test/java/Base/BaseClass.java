package Base;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
    public static ChromeDriver driver;
    private static String currentTestName;
    private static int screenshotIndex;

    @BeforeMethod
    public void preConditions(Method testMethod) {
        currentTestName = testMethod.getName().replaceAll("[^A-Za-z0-9._-]", "-");
        screenshotIndex = 1;

        ChromeOptions options = new ChromeOptions();
        options.addArguments("guest");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("http://leaftaps.com/opentaps/control/main");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        captureStepScreenshot("initial-page");
    }

    @AfterMethod
    public void postConditions(ITestResult result) {
        if (driver == null) {
            return;
        }

        String outcome = result.getStatus() == ITestResult.SUCCESS
                ? "passed"
                : result.getStatus() == ITestResult.SKIP ? "skipped" : "failed";
        try {
            captureStepScreenshot("final-" + outcome);
        } finally {
            driver.quit();
            driver = null;
        }
    }

    public static void captureStepScreenshot(String stepName) {
        Path screenshotDirectory = Paths.get("target", "screenshots");
        String fileName = String.format("%s-%02d-%s.png", currentTestName, screenshotIndex++, stepName);

        try {
            Files.createDirectories(screenshotDirectory);
            Files.write(screenshotDirectory.resolve(fileName), driver.getScreenshotAs(OutputType.BYTES));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save screenshot for step: " + stepName, e);
        }
    }
}
