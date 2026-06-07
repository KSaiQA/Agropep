package web.steps;

import com.aventstack.extentreports.ExtentTest;
import com.testing.pepsico.context.Context;
import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.context.TestInformation;
import com.testing.pepsico.launcher.BrowserLauncher;
import com.testing.pepsico.listeners.ExtentReportSetup;
import com.testing.pepsico.logging.Logging;
import com.testing.pepsico.reporting.ExtentReportManager;
import com.testing.pepsico.reporting.ScreenShot;
import com.testing.pepsico.reporting.VideoRecorder;
import io.cucumber.java.*;
import org.openqa.selenium.TakesScreenshot;

import java.awt.*;
import java.io.IOException;

import static com.testing.pepsico.context.TestContext.getDriver;
import static com.testing.pepsico.utils.FileUtil.readConfig;
import static com.testing.pepsico.utils.Strings.convertToCamelCase;
import static io.cucumber.java.Status.FAILED;
import static org.openqa.selenium.OutputType.BYTES;

public class Hooks implements Logging{

    BrowserLauncher browserLauncher = new BrowserLauncher();
    ExtentTest test;
    @BeforeAll
    public static void before_all() {
        String fileName = ExtentReportManager.getReportNameWithTimeStamp();
        String fullReportPath = System.getProperty("user.dir") + "/Report/web/" + ExtentReportManager.getScreenshotFolderPath() + "/" + fileName;
        System.out.println("Full Report Path -> " + fullReportPath);
        ExtentReportSetup.extentReports.set(ExtentReportManager.createInstance(fullReportPath, "FritoLayAg Automation Report", "FritoLayAg Automation Execution Report"));
    }

    @Before
    public void beforeHook(Scenario scenario) throws AWTException, InterruptedException, IOException {
        System.out.println("Test Started -> " + scenario.getName());
        if (TestContext.get() == null) {
            TestContext.set(new Context());
            TestContext.get().setConfig(readConfig());
        }
        browserLauncher.initiate();
        TestInformation testInformation = new TestInformation();
        testInformation.setFeatureName(convertToCamelCase(getFeatureName(scenario.getUri().toString())));
        testInformation.setScenarioName(convertToCamelCase(scenario.getName()));
        testInformation.setProject("web");
        TestContext.get().setTestInformation(testInformation);
        TestContext.get().setScenarioName(scenario.getName() + " " + scenario.getLine());
        test = ExtentReportSetup.extentReports.get().createTest(scenario.getName());
        ExtentReportSetup.extentTest.set(test);
        VideoRecorder.startRecording(scenario.getName());
    }

    @After
    public void afterHook(Scenario scenario) {
        if (scenario.getStatus() == FAILED) {
            ExtentReportSetup.extentTest.get().addScreenCaptureFromPath(ScreenShot.capture(scenario.getName()));
        }
        addScreenshot(scenario);
        VideoRecorder.stopRecording();
        browserLauncher.destroy();
        System.out.println("Test Completed -> " + scenario.getName());
        TestContext.remove();
    }

    @AfterAll
    public static void after_all() {
        if (ExtentReportSetup.extentReports.get() != null) ExtentReportSetup.extentReports.get().flush();
        
    }

    private void addScreenshot(Scenario scenario) {
        if (scenario.getStatus() == FAILED) {
            try {
                byte[] screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            } catch (Exception e) {
                scenario.log(e.getMessage());
            }
        }
    }

    private String getFeatureName(String scenarioId) {
        int beginIndex = scenarioId.lastIndexOf("/");
        int endIndex = scenarioId.indexOf(".");
        return scenarioId.substring(beginIndex + 1, endIndex);
    }

    /**
     * Takes screenshot on demand but use it wisely since after_each_step method takes screenshot at the end of each step by default
     *
     * @param scenarioName
     */
    public static void captureScreenshot(String scenarioName) {
        ExtentReportSetup.extentTest.get().addScreenCaptureFromPath(ScreenShot.capture(scenarioName));
    }

}