package com.epsoft.trustme.pages;

import java.util.Map;

import com.epsoft.trustme.excelUtils.ExcelDataProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage {


    private final String username    = "Email ID";
    private final String password    = "Password";
    private final String loginButton = "Login";

    public LoginPage(Page page) {
        super(page);
    }

    public void enterUsername() {
    	 Map<String, String> row = ExcelDataProvider.getLoginData().get(0);
        type(username, row.get(ExcelDataProvider.COL_USERNAME));
    }

    public void enterPassword() {
    	 Map<String, String> row = ExcelDataProvider.getLoginData().get(0);
        type(password, row.get(ExcelDataProvider.COL_PASSWORD));
    }

    public void clickOnLoginButton() {
    	page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                .setName(loginButton)
                .setExact(true)).click();
    }
}
