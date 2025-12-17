package com.lab.swag.utils;

import java.util.Properties;

public class ConfigUtils {
    private Properties properties;
    private static ConfigUtils configUtils;

    private ConfigUtils() {
        String env = System.getProperty("env", "production").toUpperCase();
        switch (env) {
            case "PRODUCTION":
                properties = PropertiesUtils.loadProperties("src/test/java/com/lab/swag/config/production.properties");
                break;
            case "LOCAL":
                properties = PropertiesUtils.loadProperties("src/test/java/com/lab/swag/config/local.properties");
                break;
            default:
                throw new RuntimeException("Environment is not supported: " + env);
        }
    }

    public static synchronized ConfigUtils getInstance() {
        if (configUtils == null) {
            configUtils = new ConfigUtils();
        }
        return configUtils;
    }

    public String getBaseUrl() {
        String prop = properties.getProperty("baseUrl");
        if (prop != null)
            return prop;
        throw new RuntimeException("Could not find the base URL in the property file");
    }

    public String getEmail() {
        String email = properties.getProperty("email");
        if (email != null)
            return email;
        throw new RuntimeException("Could not find the email in the property file");
    }

    public String getPassword() {
        String password = properties.getProperty("password");
        if (password != null)
            return password;
        throw new RuntimeException("Could not find the password in the property file");
    }
}
