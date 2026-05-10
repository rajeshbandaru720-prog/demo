package com.epsoft.trustme.factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesData {

    private static Properties prop;

    //Load properties only once (static block)
    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir")
                    + "/src/test/resources/Env_extent_config_files/EnvConfig.properties");

            prop.load(fis);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load EnvConfig.properties");
        }
    }

    //get Properties value
    public static String getPropertie(String key) {
        return prop.getProperty(key);
    }
}