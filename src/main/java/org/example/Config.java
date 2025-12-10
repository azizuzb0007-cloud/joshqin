package org.example;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) props.load(in);
        } catch (Exception e) {
            System.out.println("Error loading config.properties");
        }
    }

    public static String get(String key, String defaultVal) {
        String val = System.getenv(key.toUpperCase().replace('.', '_'));
        if (val != null && !val.isBlank()) return val;
        val = props.getProperty(key);
        if (val != null) return val;
        return defaultVal;
    }
}
