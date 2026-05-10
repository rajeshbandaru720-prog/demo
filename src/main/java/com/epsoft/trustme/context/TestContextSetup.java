package com.epsoft.trustme.context;

import com.epsoft.trustme.factory.PropertiesData;
import com.epsoft.trustme.managers.PageObjectManager;

public class TestContextSetup {

    public PageObjectManager pageObjectManager;
    public static String browser = PropertiesData.getPropertie("browser");
    public static String environment = PropertiesData.getPropertie("env");
    public static String tester = PropertiesData.getPropertie("tester");

    public TestContextSetup() {
        pageObjectManager = new PageObjectManager(
                com.epsoft.trustme.factory.PlaywrightFactory.getPage());
        
    }
}