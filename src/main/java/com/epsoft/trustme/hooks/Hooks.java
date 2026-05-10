package com.epsoft.trustme.hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.context.TestDataContext;
import com.epsoft.trustme.emailUitls.TestResultTracker;
import com.epsoft.trustme.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


import java.io.File;
import java.nio.file.Files;


public class Hooks {

    @Before
    public void setUp(Scenario scenario) {

        // 1. Launch browser
        PlaywrightFactory.initBrowser();

        // 2. Extent report metadata
        ExtentCucumberAdapter.getCurrentStep()
                .assignAuthor(TestContextSetup.tester)
                .assignDevice(TestContextSetup.browser);

        ExtentCucumberAdapter.addTestStepLog("Starting Scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            Page page = PlaywrightFactory.getPage();

            if (scenario.isFailed() && page != null) {

                String screenshotPath = "test-output/ExtentReport/Screenshots/"
                        + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + ".png";

                byte[] screenshot = page.screenshot(
                        new Page.ScreenshotOptions().setFullPage(true)
                );

                // Save to disk
                File file = new File(screenshotPath);
                file.getParentFile().mkdirs();
                Files.write(file.toPath(), screenshot);

                // Attach to Cucumber report
                scenario.attach(screenshot, "image/png", scenario.getName());

                // Attach to Extent report
                ExtentCucumberAdapter.getCurrentStep().fail("Screenshot",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }

        } catch (Exception e) {
            throw new RuntimeException("Screenshot failed: " + e.getMessage(), e);
        }

        // Log pass/fail in Extent
        if (scenario.isFailed()) {
            ExtentCucumberAdapter.addTestStepLog("Test FAILED: " + scenario.getName());
            TestResultTracker.failed++;
        } else {
            ExtentCucumberAdapter.addTestStepLog("Test PASSED: " + scenario.getName());
            TestResultTracker.passed++;
        }

        // Tear down browser
        PlaywrightFactory.tearDown();

        // Clear ThreadLocal — prevents memory leaks in parallel execution
        TestDataContext.clear();
    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) {
        try {
            Page page = PlaywrightFactory.getPage();
            if (scenario.isFailed() && page != null) {
                byte[] screenshot = page.screenshot(
                        new Page.ScreenshotOptions().setFullPage(true)
                );
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        } catch (Exception e) {
            throw new RuntimeException("Step screenshot failed: " + e.getMessage(), e);
        }
    }
}