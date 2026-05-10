package com.epsoft.trustme.pages;

import com.epsoft.trustme.factory.PlaywrightFactory;
import com.epsoft.trustme.reutils.DropdownHandler;
import com.epsoft.trustme.reutils.WindowsHandle;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.asserts.SoftAssert;

public class BasePage {

	protected final Page page;
	protected SoftAssert softAssert = new SoftAssert();
	private static final int TIMEOUT = 30000;
	protected DropdownHandler dropdownHandler;
	protected WindowsHandle        windowHandle; 

	public BasePage(Page page) {
		this.page = page;
		this.dropdownHandler = new DropdownHandler(page);
		this.windowHandle    = new WindowsHandle(PlaywrightFactory.getContext());
	}

	private Locator getElement(String locator) {
		return page.locator(locator);

	}

	// Click menu items (sidebar navigation)
	public void click(String locator) {
		page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions()
				.setName(locator)).click();
	}

	//Click buttonBygetby role
	public void clickButtonByRole(String locator) {
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
				.setName(locator)).click();

	}

	//Click By img
	public void clickButtonByIMG(String Locator) {
		page.getByRole(AriaRole.IMG, new Page.
				GetByRoleOptions().setName(Locator)).first().click();
	}

	public void click_by_getRole_textbox(String locator) {
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(locator)).click();
		
	}
	//Click By Text
	public void click_By_getText(String Locator) {
		page.getByText(Locator).click();

	}


	// Click buttonsByText (Login, Submit, etc.)
	public void clickButtonByText(String text) {
		page.getByText(text, new Page.GetByTextOptions().setExact(true)).click();
	}

	// Click any link
	public void clickLink(String name) {
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions()
				.setName(name)).click();
	}

	public void type(String locator, String value) {
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions()
				.setName(locator)).fill(value);
	}

	public String getText(String locator) {
		Locator element = getElement(locator);
		element.waitFor(new Locator.WaitForOptions()
				.setState(WaitForSelectorState.VISIBLE)
				.setTimeout(TIMEOUT));
		String text = element.textContent();
		return text != null ? text.trim() : "";
	}

	public String getCurrentUrl() {
		return page.url();
	}

	public void validateUrlContains(String expectedUrl) {
		page.waitForURL("**" + expectedUrl + "**");
		String actualUrl = getCurrentUrl();
		softAssert.assertTrue(actualUrl.contains(expectedUrl),
				"URL mismatch. Actual: " + actualUrl);
	}

	public void softAssertText(String locator, String expectedText) {
		softAssert.assertEquals(getText(locator), expectedText,
				"Text mismatch: " + locator);
	}

	public void softAssertVisible(String locator) {
		Locator element = getElement(locator);
		element.waitFor(new Locator.WaitForOptions()
				.setState(WaitForSelectorState.VISIBLE)
				.setTimeout(TIMEOUT));
		softAssert.assertTrue(element.isVisible(),
				"Element not visible: " + locator);
	}

	public void assertAll() {
		softAssert.assertAll();
	}

	//Scroll until element is found
	public void scroll_untill_element_found(String Locator) {

		Locator element = page.locator(Locator);
		element.scrollIntoViewIfNeeded();

	}

	//Scroll and click element
	public void scroll_click_element(String Locator) {
		Locator element = page.locator(Locator);
		element.scrollIntoViewIfNeeded();
		element.click();
	}


}
