package com.web_runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Features", glue = { "com.web_stepDefinitons", "com.web_hooks" },

		monochrome = true, dryRun = false, tags = "@Login"

)
public class TestRunner extends AbstractTestNGCucumberTests {

}
