package persistencia;

import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UsuariosJpaControllerOverridesTest {

    @Test
    void emptyEnvironmentLeavesPersistenceDefaultsUnchanged() {
        Map<String, String> overrides = UsuariosJpaController.buildPersistenceOverrides(
                null, null, null, null, null, null);

        assertTrue(overrides.isEmpty());
    }

    @Test
    void jdbcUrlUsesDatabaseCredentialsAndDriverOverrides() {
        Map<String, String> overrides = UsuariosJpaController.buildPersistenceOverrides(
                null,
                " jdbc:mysql://database:3306/javaweb ",
                "test-user",
                "test-password",
                "com.mysql.cj.jdbc.Driver",
                "MySQL");

        assertEquals("jdbc:mysql://database:3306/javaweb",
                overrides.get("jakarta.persistence.jdbc.url"));
        assertEquals("test-user", overrides.get("jakarta.persistence.jdbc.user"));
        assertEquals("test-password", overrides.get("jakarta.persistence.jdbc.password"));
        assertEquals("com.mysql.cj.jdbc.Driver",
                overrides.get("jakarta.persistence.jdbc.driver"));
        assertEquals("MySQL", overrides.get("eclipselink.target-database"));
    }

    @Test
    void postgresDatabaseUrlIsConvertedAndCredentialsAreDecoded() {
        Map<String, String> overrides = UsuariosJpaController.buildPersistenceOverrides(
                "postgresql://test%40example.com:p%40ss@database:5432/javaweb?sslmode=require",
                null,
                null,
                null,
                null,
                null);

        assertEquals("jdbc:postgresql://database:5432/javaweb?sslmode=require",
                overrides.get("jakarta.persistence.jdbc.url"));
        assertEquals("org.postgresql.Driver",
                overrides.get("jakarta.persistence.jdbc.driver"));
        assertEquals("test@example.com", overrides.get("jakarta.persistence.jdbc.user"));
        assertEquals("p@ss", overrides.get("jakarta.persistence.jdbc.password"));
    }
}
