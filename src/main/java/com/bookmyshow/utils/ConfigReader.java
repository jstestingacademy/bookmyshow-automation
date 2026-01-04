package com.bookmyshow.utils;



import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try {
            FileInputStream fis =
                new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        // Priority: JVM arg > config file
        String sysValue = System.getProperty(key);
        return (sysValue != null) ? sysValue : properties.getProperty(key);
    }
}
