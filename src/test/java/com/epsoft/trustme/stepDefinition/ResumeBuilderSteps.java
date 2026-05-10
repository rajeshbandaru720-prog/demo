package com.epsoft.trustme.stepDefinition;

import com.epsoft.trustme.context.TestContextSetup;
import com.epsoft.trustme.pages.ResumeBuilderPage;
 
import io.cucumber.java.en.Then;

public class ResumeBuilderSteps {
	TestContextSetup testContextSetup;
    ResumeBuilderPage resumeBuilderPage;
 
    public ResumeBuilderSteps(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
        resumeBuilderPage = testContextSetup.pageObjectManager
                .getResumeBuilderPage();
    }
 
    @Then("User clicks on Resume Builder")
    public void user_clicks_on_resume_builder() {
        resumeBuilderPage.clickResumeBuilder();
    }
 
    @Then("User clicks on Share Profile icon")
    public void user_clicks_on_share_profile_icon() {
        resumeBuilderPage.clickShareIcon();
    }
 
    @Then("User clicks on Copy Link")
    public void user_clicks_on_copy_link() {
        resumeBuilderPage.clickCopyLink();
    }
 
    @Then("User validates share profile link copied successfully")
    public void user_validates_share_profile_link_copied_successfully() {
        resumeBuilderPage.validateCopyLinkSuccess();
    }
 
    @Then("User closes share popup")
    public void user_closes_share_popup() {
        resumeBuilderPage.closeSharePopup();
    }
    @Then("User uploads resume")
    public void user_uploads_resume() {
        resumeBuilderPage.uploadResume();
    }

    @Then("User validates resume upload success")
    public void user_validates_resume_upload_success() {
        resumeBuilderPage.validateResumeUploadSuccess();
    }
    
    @Then("User publishes resume")
    public void user_publishes_resume() {
        resumeBuilderPage.publishResumeWithValidation();
    }
    
    @Then("User validates resume publish success")
    public void user_validates_resume_publish_success() {
    }
    
    @Then("User previews resume")
    public void user_previews_resume() {
        resumeBuilderPage.previewAndDownloadResume();
    }
    
    @Then("User validates resume download success")
    public void user_validates_resume_download_success() {
    }

}
