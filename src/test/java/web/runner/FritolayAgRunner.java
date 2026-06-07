package web.runner;

import org.testng.annotations.Test;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/web/features",
        glue = "web/steps",
        tags = "@Login",
        monochrome = true,
        plugin = {"html:target/cucumber/cucumber-html-report.html",
                "json:target/cucumber/cucumber.json",
                "pretty:target/cucumber/cucumber-pretty.txt",
                "pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"

        })
@Test
public class FritolayAgRunner extends AbstractTestNGCucumberTests {

    static {
        String tags = System.getProperty("cucumber.tags");
        if (tags != null && !tags.isEmpty()) {
            System.setProperty("cucumber.filter.tags", tags);
        }
    }
}