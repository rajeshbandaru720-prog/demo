package com.epsoft.trustme.pages;

import com.microsoft.playwright.Page;

public class DashBoardPage extends BasePage {

	// Precise locator — targets the exact "Profile" menu item in the sidebar
	private final String profileMenuItem = "Profile";

	public DashBoardPage(Page page) {
		super(page);
	}

	public void user_Navigate_To_Profile() {
		clickButtonByText(profileMenuItem);
	}
}
