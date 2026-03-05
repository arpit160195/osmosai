package com.osmosai.api.utils;

import com.osmosai.api.exceptions.ConfigurationException;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String ENV;
    private static volatile boolean initialized = false;

    static {
        try {
            ENV = System.getProperty("env", System.getenv().getOrDefault("ENV", "qa"));
            String filePath = String.format("env/%s/config.properties", ENV);
            InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream(filePath);
            if(inputStream == null) {
                System.err.println("WARNING: Failed to load configuration from " + filePath);
                throw new ConfigurationException("Failed to Load configuration" + filePath);
            }
            properties.load(inputStream);
            inputStream.close();
            initialized = true;
            System.out.println("INFO: Loaded config for environment: " + ENV);
        } catch(ConfigurationException e) {
            System.err.println("ERROR: Configuration error - " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("ERROR: Unexpected error while loading configuration - " + e.getMessage());
            throw new ConfigurationException("Failed to load configuration", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String value = properties.getProperty(key);
        if(value == null) {
            throw new ConfigurationException("Missing configuration for key: " + key);
        }
        return value.trim();
    }

    public static String getEnv() {
        return ENV;
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        try {
            return Integer.parseInt(get(key));
        } catch(NumberFormatException e){
            throw new ConfigurationException("Invalid integer for key: " + key, e);
        }
    }

}
