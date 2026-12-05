package org.libmansys.dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

/**
 * Database connection settings, loaded once. Environment variables win over db.properties on the classpath.
 */
public final class DatabaseConfig {
    static final String ENV_URL = "LIBMANSYS_DB_URL";
    static final String ENV_USER = "LIBMANSYS_DB_USER";
    static final String ENV_PASSWORD = "LIBMANSYS_DB_PASSWORD";
    static final String KEY_URL = "db.url";
    static final String KEY_USER = "db.user";
    static final String KEY_PASSWORD = "db.password";
    static final String PROPERTIES_FILE = "db.properties";

    private static DatabaseConfig instance;

    private final String url;
    private final String user;
    private final String password;

    private DatabaseConfig(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public static synchronized DatabaseConfig getInstance() {
        if (instance == null) {
            instance = from(loadPropertiesFile(), System.getenv());
        }
        return instance;
    }

    static DatabaseConfig from(Properties file, Map<String, String> env) {
        return new DatabaseConfig(
                setting(env, ENV_URL, file, KEY_URL),
                setting(env, ENV_USER, file, KEY_USER),
                setting(env, ENV_PASSWORD, file, KEY_PASSWORD));
    }

    private static String setting(Map<String, String> env, String envName, Properties file, String key) {
        String value = env.get(envName);
        if (isBlank(value)) {
            value = file.getProperty(key);
        }
        if (isBlank(value)) {
            throw new IllegalStateException(
                    "Missing database setting: set " + envName + " or " + key + " in " + PROPERTIES_FILE);
        }
        return value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static Properties loadPropertiesFile() {
        Properties properties = new Properties();
        try (InputStream in = DatabaseConfig.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (in != null) {
                properties.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + PROPERTIES_FILE, e);
        }
        return properties;
    }

    public String url() {
        return url;
    }

    public String user() {
        return user;
    }

    public String password() {
        return password;
    }
}
