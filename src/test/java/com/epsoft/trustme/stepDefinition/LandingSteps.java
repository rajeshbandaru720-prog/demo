package com.epsoft.trustme.stepDefinition;

import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.pages.LandingPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LandingSteps {

	TestContextSetup testContextSetup;
	LandingPage landingPage;
	
	public LandingSteps(TestContextSetup testContextSetup) {
	    this.testContextSetup = testContextSetup;
	    this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
	}

	@When("user is on landing page")
	public void user_is_on_landing_page() {
		landingPage.navigateToLandingPage();
	}
	@And("Click on Login button from Landing Page")
	public void user_click_on_login_from_landing_page() {
		
		landingPage.clickOnLoginButton();
	}
	@Then("Validate the Url")
	public void validate_the_url() {
		landingPage.validateCurrentUrl();
		landingPage.assertAll();
		
	}
	
}