package com.epsoft.trustme.reutils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

/**
 * DropdownHandler
 * Package: reUtils
 *
 * Handles all dropdown interactions in Playwright.
 * Supports both:
 *   - Native HTML <select> dropdowns
 *   - Custom UI dropdowns (div / ul / li based)
 *
 * How it fits into the framework:
 *   DropdownHandler is created as an object in BasePage
 *   → All page classes inherit it via BasePage
 *   → Step definitions call it through the page object
 */
public class DropdownHandler {

    private final Page page;

    public DropdownHandler(Page page) {
        this.page = page;
    }

    // ── Native HTML <select> Dropdowns ────────────────────────────────────────

    /**
     * Selects an option by its visible text.
     * Example: selectByText("select#country", "India")
     */
    public void selectByText(String locator, String visibleText) {
        page.selectOption(locator, new SelectOption().setLabel(visibleText));
    }

    /**
     * Selects an option by its value attribute.
     * Example: selectByValue("select#country", "IN")
     */
    public void selectByValue(String locator, String value) {
        page.selectOption(locator, new SelectOption().setValue(value));
    }

    /**
     * Selects an option by its zero-based index.
     * Example: selectByIndex("select#country", 2)
     */
    public void selectByIndex(String locator, int index) {
        page.selectOption(locator, new SelectOption().setIndex(index));
    }

    // ── Custom UI Dropdowns (div / ul / li) ───────────────────────────────────

    /**
     * Clicks the dropdown to open it, then selects the option by visible text.
     * Example: selectCustomDropdown("#city-dropdown", "Hyderabad")
     */
    public void selectCustomDropdown(String dropdownLocator, String optionText) {
        page.locator(dropdownLocator).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions()
                .setName(optionText)).click();
    }

    /**
     * Clicks the dropdown to open it, then selects option by visible text match.
     * Use this when options are plain text elements (span/li/div).
     * Example: selectCustomDropdownByText("#city-dropdown", "Hyderabad")
     */
    public void selectCustomDropdownByText(String dropdownLocator, String optionText) {
        page.locator(dropdownLocator).click();
        page.getByText(optionText, new Page.GetByTextOptions().setExact(true)).click();
    }

    /**
     * Clicks the dropdown to open it, then selects option by index.
     * Example: selectCustomDropdownByIndex("#city-dropdown", 1)
     */
    public void selectCustomDropdownByIndex(String dropdownLocator, int index) {
        page.locator(dropdownLocator).click();
        page.locator(dropdownLocator + " li").nth(index).click();
    }

    // ── Validation ────────────────────────────────────────────────────────────

    /**
     * Returns the currently selected option text from a native <select>.
     * Example: getSelectedText("select#country") → "India"
     */
    public String getSelectedText(String locator) {
        return (String) page.evalOnSelector(
                locator,
                "el => el.options[el.selectedIndex].text"
        );
    }
}