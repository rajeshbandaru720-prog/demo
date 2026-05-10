package com.epsoft.trustme.stepDefinition;

import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.pages.DashBoardPage;

import io.cucumber.java.en.When;


public class DashBoardSteps {
	
	TestContextSetup testContextSetup;
	DashBoardPage dashBoardPage;
	
	public DashBoardSteps(TestContextSetup testContextSetup) {
		 this.testContextSetup = testContextSetup;
		    this.dashBoardPage = testContextSetup.pageObjectManager.getDashBoard();
	}
	@When("User Open Profile Page")
	public void user_Open_Profile_Page() {
		dashBoardPage.user_Navigate_To_Profile();	
	}

}
