package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import logica.Usuarios;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
class UsuariosJpaControllerIT {

    @Container
    private static final MySQLContainer<?> MYSQL = new MySQLContainer<>("mysql:8.4")
            .withDatabaseName("javaweb")
            .withUsername("test-user")
            .withPassword("test-password");

    private static EntityManagerFactory entityManagerFactory;
    private UsuariosJpaController controller;

    @BeforeAll
    static void createEntityManagerFactory() {
        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", MYSQL.getJdbcUrl());
        properties.put("jakarta.persistence.jdbc.user", MYSQL.getUsername());
        properties.put("jakarta.persistence.jdbc.password", MYSQL.getPassword());
        properties.put("jakarta.persistence.jdbc.driver", "com.mysql.cj.jdbc.Driver");
        properties.put("jakarta.persistence.schema-generation.database.action", "drop-and-create");
        entityManagerFactory = Persistence.createEntityManagerFactory("PersonalPagePU", properties);
    }

    @AfterAll
    static void closeEntityManagerFactory() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }

    @BeforeEach
    void cleanDatabase() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.createQuery("DELETE FROM Usuarios").executeUpdate();
            entityManager.getTransaction().commit();
        } finally {
            entityManager.close();
        }
        controller = new UsuariosJpaController(entityManagerFactory);
    }

    @Test
    void createPersistsUserThatCanBeReadBack() {
        Usuarios user = new Usuarios(0, "12345678", "Maria", "Lopez", "+54 11 5555-1234");

        controller.create(user);

        List<Usuarios> storedUsers = controller.findUsuariosEntities();
        assertEquals(1, storedUsers.size());
        assertTrue(storedUsers.get(0).getId() > 0);
        assertEquals("12345678", storedUsers.get(0).getDni());
        assertEquals("Maria", storedUsers.get(0).getNombre());
        assertEquals("Lopez", storedUsers.get(0).getApellido());
        assertEquals("+54 11 5555-1234", storedUsers.get(0).getTelefono());
    }

    @Test
    void countReflectsPersistedUsers() {
        controller.create(new Usuarios(0, "12345678", "Maria", "Lopez", "555"));
        controller.create(new Usuarios(0, "87654321", "Juan", "Perez", "556"));

        assertEquals(2, controller.getUsuariosCount());
    }
}
