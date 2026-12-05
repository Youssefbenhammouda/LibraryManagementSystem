package org.libmansys.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseConfigTest {

    private Properties file;
    private Map<String, String> env;

    @BeforeEach
    void setUp() {
        file = new Properties();
        file.setProperty(DatabaseConfig.KEY_URL, "jdbc:mysql://localhost:3306/library");
        file.setProperty(DatabaseConfig.KEY_USER, "library_user");
        file.setProperty(DatabaseConfig.KEY_PASSWORD, "secret");
        env = new HashMap<>();
    }

    @Test
    void readsAllSettingsFromThePropertiesFile() {
        DatabaseConfig config = DatabaseConfig.from(file, env);

        assertAll(
                () -> assertEquals("jdbc:mysql://localhost:3306/library", config.url()),
                () -> assertEquals("library_user", config.user()),
                () -> assertEquals("secret", config.password())
        );
    }

    @Test
    void environmentVariableOverridesTheFile() {
        env.put(DatabaseConfig.ENV_PASSWORD, "from-env");

        DatabaseConfig config = DatabaseConfig.from(file, env);

        assertEquals("from-env", config.password());
    }

    @Test
    void missingPasswordFailsWithTheKeyName() {
        file.remove(DatabaseConfig.KEY_PASSWORD);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> DatabaseConfig.from(file, env));

        assertTrue(e.getMessage().contains(DatabaseConfig.KEY_PASSWORD));
    }

    @Test
    void blankValueCountsAsMissing() {
        file.setProperty(DatabaseConfig.KEY_URL, "   ");

        assertThrows(IllegalStateException.class, () -> DatabaseConfig.from(file, env));
    }

    @Test
    void valuesAreTrimmed() {
        file.setProperty(DatabaseConfig.KEY_USER, "  library_user  ");

        assertEquals("library_user", DatabaseConfig.from(file, env).user());
    }
}
