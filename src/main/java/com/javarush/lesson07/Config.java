package com.javarush.lesson07;

import java.io.IOException;
import java.util.Properties;

public class Config {

    private static final Properties properties=new Properties();

    static {
        try {
            properties.load(Config.class.getResourceAsStream("/application.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
