package com.epsoft.trustme.pages;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.Location;

public class JobPage extends BasePage {

	private final String JobModule_SideMenu = "Jobs Jobs";
	private final String Search = "Search for jobs";
	private final String SerachTextfield = "Enter keyword / designation";
	private final String Selcet_Exp ="Select experience";
	private final String Selecet_Exp_1Year ="1 Year";
	private final String LocationTextFiled="Enter location";
	private final String SearchButton = "search search";
	private final String Location_ViewMore ="//span[normalize-space()='View More (32)']";
	private final String getAllLocations ="/html/body/div[3]/div/div[2]/div/div[1]/div/div[2]/div/div[2]/div/div/div"; 
	private final String Location_ApplyButton ="Apply";
	private final String WorkModeHybrid ="//input[@value='H']";
	private final String Workmode_Remote="//input[@value='R']";
	private final String PostedDate_title="Optiqa Systems";
	private final String serach_location_check_box= "label[class='ant-checkbox-wrapper flex-shrink-0 css-1f1hfxc'] input[type='checkbox']";
	private final String Sort_DefultSelceted ="span.ant-select-selection-item";
	private final String jobList="div.jsx-4ca7bff4b5355096.job-items.space-y-4.min-h-\\[200px\\].relative";
	private final String SortByRecent =":text('Most Recent')";
	private final String JobName="Java Applet Developer";
	private final String SaveJob=".ant-image-img.css-77qn69[width='35']";
	private final String Share="//img[@alt='Share']";
	private final String Share_job_copy="//button[@title='Copy link']//*[name()='svg']";
	private final String Copy_Job_sucess_message ="Link copied to clipboard!";
	private final String Job_Apply_Button="Apply Now";
	private final String EmploymentVerificationRequired_title_popup="Employment Verification Required";
	private final String ViewSimilarJobsButton="View Similar Jobs";
	private final String JobDescription_on_Card ="//span[contains(text(),'Manage deployments and infrastructure automation. ')]";
	public  Page childPage;




	public JobPage(Page page) {
		super(page);

	}

	public void Scoll_click(String locator) {
		Locator skillsText = page.locator(locator).first();

		skillsText.scrollIntoViewIfNeeded();
		skillsText.click();

		page.waitForLoadState(LoadState.NETWORKIDLE);
	}

	public void Scoll(String locator) {
		Locator element = page.locator(locator).first();

		element.scrollIntoViewIfNeeded();

		page.waitForLoadState(LoadState.NETWORKIDLE);
	}


	//job_SideMenu
	public void job_SideMenu() {
		click(JobModule_SideMenu);
	}
	//search_Jobs
	public void search_Jobs() {
		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		click_By_getText(Search);
		type(SerachTextfield, "Java");
		clickButtonByRole(Selcet_Exp);
		clickButtonByText(Selecet_Exp_1Year);
		click_by_getRole_textbox(LocationTextFiled);
		type(LocationTextFiled, "Anywhere");
		clickButtonByRole(SearchButton);
	}
	//apply_Location_Fileters
	public void apply_Location_Fileters() {

		page.waitForLoadState(LoadState.DOMCONTENTLOADED);

		List<String> expectedLocations =
				Arrays.asList("Anywhere");

		// Small wait for filters rendering
		page.waitForTimeout(3000);

		// Click View More if available
		Locator viewMore =
				page.locator("//span[contains(text(),'View More')]");
		if (viewMore.count() > 0) {
			viewMore.first().click(
					new Locator.ClickOptions().setForce(true));
			page.waitForTimeout(2000);
		}

		for (String location : expectedLocations) {
			page.getByRole(AriaRole.TEXTBOX).fill(location);
			page.waitForTimeout(2000);
			if (page.locator(serach_location_check_box).isVisible()) {
				Locator locationOption =
						page.locator("//span[contains(text(),'" + location + "')]");
				if (locationOption.count() > 0) {
					// Click location
					locationOption.first().click(
							new Locator.ClickOptions().setForce(true));
				} else {
					System.out.println(location + " location not found");
				}
			}
		}
		clickButtonByRole(Location_ApplyButton);
	}

	//apply_Skils_Fileters
	public void apply_WorkMode_Fileters() {
		Scoll_click(Workmode_Remote);
	}
	//apply_Skils_Fileters
	public void apply_Skils_Fileters() {
		List<String> Skils =
				Arrays.asList("Java");
		for (String skil : Skils) {
			Locator skillsText = page.locator("//input[@value='"+skil+"']").first();
			skillsText.scrollIntoViewIfNeeded();
			skillsText.click();
		}

	}
	//apply_HireType_Fileters
	public void apply_HireType_Fileters() {
		List<String> HireTypes =
				Arrays.asList("Full-Time");
		for (String HireType : HireTypes) {
			Locator skillsText = page.locator("//input[@value='"+HireType+"']").first();
			skillsText.scrollIntoViewIfNeeded();
			skillsText.click();
		}

	}

	//Sort_by_Relevant
	public void Sort_by_Relevant() {

		Locator dropdown = page.locator(Sort_DefultSelceted);

		dropdown.scrollIntoViewIfNeeded();
		dropdown.click();

		Locator relevantOption =
				page.getByText("Relevant", new Page.GetByTextOptions().setExact(true)).first();

		relevantOption.waitFor(
				new Locator.WaitForOptions().setTimeout(10000));

		relevantOption.click();

		page.waitForLoadState(LoadState.NETWORKIDLE);
	}
	//Sort_by_Recent
	public void Sort_by_Recent() {

		Locator dropdown = page.locator(Sort_DefultSelceted);

		dropdown.waitFor();
		dropdown.scrollIntoViewIfNeeded();
		dropdown.click();

		Locator recentOption =
				page.getByText("Most Recent",
						new Page.GetByTextOptions().setExact(true));

		recentOption.waitFor();
		recentOption.click();

		page.waitForLoadState(LoadState.NETWORKIDLE);
	}
	//Sort_by_Recommended
	public void Sort_by_Recommended() {

		Locator dropdown = page.locator(Sort_DefultSelceted);

		dropdown.waitFor();
		dropdown.scrollIntoViewIfNeeded();
		dropdown.click();

		Locator recommendedOption =
				page.getByText("Recommended",
						new Page.GetByTextOptions().setExact(true));

		recommendedOption.waitFor();
		recommendedOption.click();

		page.waitForLoadState(LoadState.NETWORKIDLE);


	}

	// View Job Details
	public void view_Job_Details() {

		// Wait for page load
		page.waitForLoadState(LoadState.DOMCONTENTLOADED);

		click_By_getText(Search);
		type(SerachTextfield, "DevOps Engineer");
		clickButtonByRole(SearchButton);

		Scoll_click(JobDescription_on_Card);

		//	    // Job locator
		Locator job = page.locator(JobDescription_on_Card)
				.first();

		// Wait until visible
		job.waitFor(new Locator.WaitForOptions().setTimeout(30000));

		// Scroll to element
		job.scrollIntoViewIfNeeded();

		// Open child window
		childPage = page.waitForPopup(() -> {
			job.click();
		});

		// Wait for child page load
		childPage.waitForLoadState();
	}


	// Save Job
	public void save_job() {

		childPage.waitForLoadState();

		Locator saveButton = childPage.locator(SaveJob);

		saveButton.waitFor(
				new Locator.WaitForOptions().setTimeout(10000));

		saveButton.scrollIntoViewIfNeeded();

		saveButton.click();

		System.out.println("Job Saved Successfully");
	}


	// Share Job
	public void share_job() {

		childPage.waitForLoadState();

		Locator shareButton = childPage.locator(Share);

		// Wait for share button
		shareButton.waitFor(
				new Locator.WaitForOptions().setTimeout(15000));

		// Scroll and click
		shareButton.scrollIntoViewIfNeeded();

		shareButton.click();

		// Copy link button
		Locator copyButton = childPage.locator(Share_job_copy);

		copyButton.waitFor(
				new Locator.WaitForOptions().setTimeout(10000));

		copyButton.click();

		// Validate success message
		childPage.getByText(
				Copy_Job_sucess_message,
				new Page.GetByTextOptions().setExact(true)
				).waitFor();

		// Wait for visibility
		childPage.waitForTimeout(3000);

		//	    // Close child window
		//	    childPage.close();
		//
		//	    // Switch back to parent page
		//	    page.bringToFront();


	}

	public void apply_Job() {

	    childPage.waitForLoadState(LoadState.NETWORKIDLE);

	    Locator applyButton =
	            childPage.getByRole(
	                    AriaRole.BUTTON,
	                    new Page.GetByRoleOptions()
	                    .setName(Job_Apply_Button))
	                    .first();

	    applyButton.waitFor(
	            new Locator.WaitForOptions()
	            .setTimeout(20000));

	    applyButton.scrollIntoViewIfNeeded();

	    applyButton.click();

	    childPage.waitForLoadState(LoadState.NETWORKIDLE);

	    Locator verificationPopup =
	            childPage.getByText(
	                    EmploymentVerificationRequired_title_popup,
	                    new Page.GetByTextOptions().setExact(true));

	    if (verificationPopup.count() > 0 &&
	            verificationPopup.isVisible()) {

	        childPage.getByText(
	                "Cancel",
	                new Page.GetByTextOptions().setExact(true))
	                .click();

	        System.out.println(
	                "Employment Verification Popup Displayed");

	    } else {

	        Locator activeResume =
	                childPage.getByText(
	                        "Active",
	                        new Page.GetByTextOptions().setExact(true));

	        activeResume.waitFor();

	        activeResume.scrollIntoViewIfNeeded();

	        activeResume.click();

	        childPage.waitForLoadState(LoadState.NETWORKIDLE);

	        Locator similarJobs =
	                childPage.getByText(
	                        ViewSimilarJobsButton,
	                        new Page.GetByTextOptions().setExact(true));

	        similarJobs.waitFor();

	        System.out.println(
	                "Job Applied Successfully");
	    }
	}

}


