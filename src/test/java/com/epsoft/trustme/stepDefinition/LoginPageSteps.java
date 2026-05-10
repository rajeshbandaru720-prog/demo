package com.epsoft.trustme.stepDefinition;



import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageSteps {

	TestContextSetup testContextSetup;
	LoginPage loginPage;

	public LoginPageSteps(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		loginPage =  testContextSetup.pageObjectManager
				.getLoginPage();
		
		
	}

	@Given("User enter username")
	public void user_enter_username() {
		loginPage.enterUsername();;
		
	}
	@When("User Enter password")
	public void user_Enter_password() {
		loginPage.enterPassword();	
	}
	@Then("User Click on Login Button")
	public void user_Click_on_Login_Button() {
		loginPage.clickOnLoginButton();

	}

}
