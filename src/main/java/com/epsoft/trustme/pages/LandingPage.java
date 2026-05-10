package com.epsoft.trustme.pages;

import com.epsoft.trustme.factory.PropertiesData;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

public class LandingPage extends BasePage {

    private final String loginButton = "Login";

    public LandingPage(Page page) {
        super(page);
    }

    public void navigateToLandingPage() {
        page.navigate(
            PropertiesData.getPropertie("url"),
            new Page.NavigateOptions()
                .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
        );
    }

    public void validateCurrentUrl() {
        validateUrlContains(PropertiesData.getPropertie("url"));
    }

    public void clickOnLoginButton() {
    	clickButtonByRole(loginButton); // Login on landing page is a BUTTON not MENUITEM
    }
}
