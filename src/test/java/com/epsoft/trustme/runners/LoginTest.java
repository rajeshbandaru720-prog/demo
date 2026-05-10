package com.epsoft.trustme.runners;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.DataProvider;

import com.epsoft.trustme.emailUitls.EmailConfiguration;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/featureFiles/End2End_JobSeeker.feature",
        	glue = {"com.epsoft.trustme.stepDefinition", "com.epsoft.trustme.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "rerun:target/failed_scenarios.txt"
        },
        tags = "@smoke"
)
public class LoginTest extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {

    	 return super.scenarios(); 
    }

    static {
        System.setProperty("extent.properties.file",
                "src/test/resources/Env_extent_config_files/extent.properties");
    }

    @AfterSuite
    public void sendReportAfterExecution() {
        EmailConfiguration.sendReport();
    }
}