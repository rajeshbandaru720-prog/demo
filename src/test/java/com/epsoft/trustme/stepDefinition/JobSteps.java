package com.epsoft.trustme.stepDefinition;

import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.pages.JobPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class JobSteps {


	TestContextSetup testContextSetup;
	JobPage jobPage;


	public JobSteps(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		this.jobPage = testContextSetup.pageObjectManager.getJobPage();
	}

	@When("User open the job module")
	public void open_Job_Module() {
		jobPage.job_SideMenu();	
	}
	@Then("user search the job")
	public void search_job() {
		jobPage.search_Jobs();;	
	}
	@And("user apply Job Fileters")
	public void apply_job_filter() {
		jobPage.apply_Location_Fileters();

	}
	@And("user apply workmode filters")
	public void user_apply_workmode_filters() {
		jobPage.apply_WorkMode_Fileters();
	}
	@And("user apply skills filters")
	public void apply_skills_filters() {
		jobPage.apply_Skils_Fileters();
	}
	@And("user apply sort by relevant")
	public void Sort_by_Relevant() {
		jobPage.Sort_by_Relevant();

	}
	@And("user apply sort by recommended")
	public void Sort_by_Recommended() {
		jobPage.Sort_by_Recommended();

	}
	@And("user apply sort by reecent")
	public void Sort_by_Recent() {
		jobPage.Sort_by_Recent();

	}
	@And("user view Job Details")
	public void view_Job_Details() {
		jobPage.view_Job_Details();

	}

	@And("user share job")
	public void share_job() {
		jobPage.share_job();
	}
	@And("user Save job")
	public void save_job() {
		jobPage.view_Job_Details();

	}	
	@And("user apply the job")
	public void apply_Job() {
		jobPage.apply_Job();

	}

}


