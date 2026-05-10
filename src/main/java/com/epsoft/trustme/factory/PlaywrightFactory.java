package com.epsoft.trustme.factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;
import java.awt.Toolkit;
import java.awt.Dimension;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    // Thread-safe instances
    private static ThreadLocal<Playwright>     tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser>        tlBrowser    = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlContext    = new ThreadLocal<>();
    private static ThreadLocal<Page>           tlPage       = new ThreadLocal<>();

    // Each thread loads its own copy of properties
    private static ThreadLocal<Properties> tlProp = new ThreadLocal<>();

    private static Properties loadProp() {
        Properties p = new Properties();
        try {
            FileInputStream ip = new FileInputStream(
                System.getProperty("user.dir") +
                "/src/test/resources/Env_extent_config_files/EnvConfig.properties"
            );
            p.load(ip);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file", e);
        }
        return p;
    }

    public static Page initBrowser() {

        // Load properties fresh for each thread
        if (tlProp.get() == null) {
            tlProp.set(loadProp());
        }

        Properties prop = tlProp.get();
        String browserName = prop.getProperty("browser");

        if (browserName == null || browserName.trim().isEmpty()) {
            throw new RuntimeException("'browser' property not found in EnvConfig.properties");
        }

        // Get actual screen resolution for maximized window
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
       // int width  = (int) screenSize.getWidth();
       // int height = (int) screenSize.getHeight();

        tlPlaywright.set(Playwright.create());

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setArgs(Arrays.asList(
                		"--start-maximized",
                        "--disable-infobars"
                ));

        switch (browserName.trim().toLowerCase()) {

            case "chromium":
                tlBrowser.set(tlPlaywright.get().chromium().launch(launchOptions));
                break;

            case "firefox":
                tlBrowser.set(tlPlaywright.get().firefox().launch(launchOptions));
                break;

            case "webkit":
                tlBrowser.set(tlPlaywright.get().webkit().launch(launchOptions));
                break;

            default:
                throw new RuntimeException("Invalid browser name: " + browserName);
        }

//        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
//                .setViewportSize(width, height);
        

        // Important for full maximize
        Browser.NewContextOptions contextOptions =
                new Browser.NewContextOptions()
                        .setViewportSize(null);

        tlContext.set(tlBrowser.get().newContext(contextOptions));
        tlPage.set(tlContext.get().newPage());

        tlPage.get().navigate(prop.getProperty("url"));

        return getPage();
    }

    public static Page getPage() {
        return tlPage.get();
    }
    
    public static BrowserContext getContext() {
        return tlContext.get();
    }

    public static void tearDown() {

        if (tlPage.get() != null) {
            tlPage.get().close();
            tlPage.remove();
        }

        if (tlContext.get() != null) {
            tlContext.get().close();
            tlContext.remove();
        }

        if (tlBrowser.get() != null) {
            tlBrowser.get().close();
            tlBrowser.remove();
        }

        if (tlPlaywright.get() != null) {
            tlPlaywright.get().close();
            tlPlaywright.remove();
        }

        // Clear props for this thread
        tlProp.remove();
    }
}
