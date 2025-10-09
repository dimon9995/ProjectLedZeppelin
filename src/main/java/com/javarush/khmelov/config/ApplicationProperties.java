package com.javarush.khmelov.config;

import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

public class ApplicationProperties extends Properties {

    private static final Logger log = LoggerFactory.getLogger(ApplicationProperties.class);

    public static final String HIBERNATE_CONNECTION_URL = "hibernate.connection.url";
    public static final String HIBERNATE_CONNECTION_USERNAME = "hibernate.connection.username";
    public static final String HIBERNATE_CONNECTION_PASSWORD = "hibernate.connection.password";
    public static final String HIBERNATE_CONNECTION_DRIVER_CLASS = "hibernate.connection.driver_class";
    public static final String ENV_EXPRESSION = "\\$\\{[A-Z_]+:.+}";

    @SneakyThrows
    public ApplicationProperties() {
        this.load(new FileReader(CLASSES_ROOT + "/application.properties"));
        scanEnvironmentData();
        try {
            String driver = this.getProperty(HIBERNATE_CONNECTION_DRIVER_CLASS);
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void scanEnvironmentData() {

        final Map<String, String> envMap = System.getenv();
        this.forEach((key, value) -> {
            if (value.toString().matches(ENV_EXPRESSION)) {
                String[] parts = value.toString().replace("${", "")
                        .replace("}", "")
                        .split(":", 2);
                if (parts.length == 2) {
                    String envKey = parts[0];
                    String devValue = parts[1];
                    String actualValue = envMap.getOrDefault(envKey, devValue);
                    put(key, actualValue);
                }
            }
            log.info("========= Found environment variable {}: {}", key, get(key));
        });
    }

    //any runtime
    public final static Path CLASSES_ROOT = Paths.get(URI.create(
            Objects.requireNonNull(
                    ApplicationProperties.class.getResource("/")
            ).toString()));

    //only in Tomcat (not use in tests)
    public final static Path WEB_INF = CLASSES_ROOT.getParent();
}
