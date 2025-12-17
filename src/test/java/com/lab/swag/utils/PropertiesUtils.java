package com.lab.swag.utils;

import java.io.*;
import java.util.Properties;

public class PropertiesUtils {

    public static Properties loadProperties(String filepath) {
        File file = new File(filepath);
        try (InputStream inputStream = new FileInputStream(file)) {
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found: " + filepath, e);
        } catch (IOException e) {
            throw new RuntimeException("Error while loading properties file: " + filepath, e);
        }
    }
}

