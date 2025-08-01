package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features",
        glue = "stepDefinitions", monochrome = true,
        plugin = {"pretty", "html:target/cucumberGetProducts.htm"},
tags = "@Login")
public class TestNGRunner_GetProducts extends AbstractTestNGCucumberTests {
}
