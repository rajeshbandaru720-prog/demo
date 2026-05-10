package com.epsoft.trustme.managers;

import com.epsoft.trustme.pages.DashBoardPage;
import com.epsoft.trustme.pages.JobPage;
import com.epsoft.trustme.pages.LandingPage;
import com.epsoft.trustme.pages.LoginPage;
import com.microsoft.playwright.Page;
import com.epsoft.trustme.pages.ResumeBuilderPage;

public class PageObjectManager {

    private final Page page;
    private LandingPage landingPage;
    private LoginPage loginPage;
    private DashBoardPage dashBoardPage;
    private ResumeBuilderPage resumeBuilderPage;
    private JobPage jobPage;

    public PageObjectManager(Page page) {
        this.page = page;
    }

    public LandingPage getLandingPage() {
        return (landingPage == null)
                ? landingPage = new LandingPage(page)
                : landingPage;
    }
    
    public  LoginPage getLoginPage() {
    	return (loginPage == null )
    			? loginPage = new LoginPage(page)
    			:loginPage;
	}
    
    public DashBoardPage getDashBoard() {
    	return (dashBoardPage == null)
    			? dashBoardPage = new DashBoardPage(page)
    			:dashBoardPage;
		
	}
    
    public ResumeBuilderPage getResumeBuilderPage() {
        return (resumeBuilderPage == null)
                ? resumeBuilderPage = new ResumeBuilderPage(page)
                : resumeBuilderPage;
    }
    public JobPage getJobPage() {
    	return (jobPage == null)
    			? jobPage = new JobPage(page)
    			:jobPage;
		
	}
}