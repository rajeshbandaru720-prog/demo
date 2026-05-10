package com.epsoft.trustme.reutils;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;

public class WindowsHandle {

    private final BrowserContext context;

    public WindowsHandle(BrowserContext context) {
        this.context = context;
    }

    /**
     * Waits for new window, then switches using URL match
     */
    public Page switchToChildWindowByUrl(Runnable action, String urlFragment) {

        // Wait for new tab to open
        Page newPage = context.waitForPage(action);
        newPage.waitForLoadState();

        // Find correct page by URL
        for (Page page : context.pages()) {
            if (page.url().contains(urlFragment)) {
                page.bringToFront();
                return page;
            }
        }

        throw new RuntimeException("No window found with URL: " + urlFragment);
    }

    /**
     * Switch back to parent window (index 0)
     */
    public Page switchToParentWindow() {
        Page parent = context.pages().get(0);
        parent.bringToFront();
        return parent;
    }
}