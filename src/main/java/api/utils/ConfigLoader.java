package api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static ConfigLoader configLoader;
    private final Properties properties;

    private ConfigLoader() {
        properties = new Properties();

        try (InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties file not found in src/main/resources");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file", e);
        }
    }

    public static ConfigLoader getInstance() {
        if (configLoader == null) {
            configLoader = new ConfigLoader();
        }
        return configLoader;
    }

    private String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Missing value for key: " + key);
        }

        return value.trim();
    }

    public String getBaseUri() {
        return getProperty("base_uri");
    }

    public String getBasePath() {
        return getProperty("base_path");
    }

    public String getAccountBaseUri() {
        return getProperty("account_base_uri");
    }

    public String getAccountBasePath() {
        return getProperty("account_base_path");
    }

    public String getClientId() {
        return getProperty("client_id");
    }

    public String getClientSecret() {
        return getProperty("client_secret");
    }

    public String getRefreshToken() {
        return getProperty("refresh_token");
    }

    public String getGrantType() {
        return getProperty("grant_type");

    }
        public String getUser() {
            return getProperty("user");
        }
}