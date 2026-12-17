/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import logica.Usuarios;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author user
 */
public class UsuariosJpaController implements Serializable {

    public UsuariosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
        
    }

    public UsuariosJpaController() {
        Map<String, String> overrides = buildPersistenceOverrides(
                System.getenv("DATABASE_URL"),
                System.getenv("DB_URL"),
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD"),
                System.getenv("DB_DRIVER"),
                System.getenv("DB_PLATFORM")
        );
        if (overrides.isEmpty()) {
            emf = Persistence.createEntityManagerFactory("PersonalPagePU");
        } else {
            emf = Persistence.createEntityManagerFactory("PersonalPagePU", overrides);
        }
    }

    static Map<String, String> buildPersistenceOverrides(
            String databaseUrl,
            String dbUrl,
            String dbUser,
            String dbPassword,
            String dbDriver,
            String dbPlatform) {
        Map<String, String> props = new HashMap<>();

        if (dbPlatform != null && !dbPlatform.isBlank()) {
            props.put("eclipselink.target-database", dbPlatform.trim());
        }

        if (databaseUrl != null && !databaseUrl.isBlank()) {
            String trimmed = databaseUrl.trim();
            if (trimmed.startsWith("postgres://") || trimmed.startsWith("postgresql://")) {
                URI uri = URI.create(trimmed);
                String host = uri.getHost();
                int port = uri.getPort();
                String path = uri.getPath();
                String query = uri.getQuery();

                StringBuilder jdbcUrl = new StringBuilder("jdbc:postgresql://").append(host);
                if (port != -1) {
                    jdbcUrl.append(":").append(port);
                }
                jdbcUrl.append(path != null ? path : "");
                if (query != null && !query.isBlank()) {
                    jdbcUrl.append("?").append(query);
                }

                props.put("jakarta.persistence.jdbc.url", jdbcUrl.toString());
                props.put("jakarta.persistence.jdbc.driver", "org.postgresql.Driver");

                String userInfo = uri.getRawUserInfo();
                if (userInfo != null && !userInfo.isBlank()) {
                    String[] parts = userInfo.split(":", 2);
                    props.put("jakarta.persistence.jdbc.user", URLDecoder.decode(parts[0], StandardCharsets.UTF_8));
                    props.put("jakarta.persistence.jdbc.password",
                            parts.length > 1 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "");
                }
                return props;
            }
            if (trimmed.startsWith("jdbc:")) {
                dbUrl = trimmed;
            }
        }

        if (dbUrl != null && !dbUrl.isBlank()) {
            props.put("jakarta.persistence.jdbc.url", dbUrl.trim());
            if (dbUser != null) {
                props.put("jakarta.persistence.jdbc.user", dbUser);
            }
            if (dbPassword != null) {
                props.put("jakarta.persistence.jdbc.password", dbPassword);
            }
            if (dbDriver != null && !dbDriver.isBlank()) {
                props.put("jakarta.persistence.jdbc.driver", dbDriver.trim());
            } else if (dbUrl.trim().startsWith("jdbc:postgresql:")) {
                props.put("jakarta.persistence.jdbc.driver", "org.postgresql.Driver");
            }
        }

        return props;
    }
    
    public void create(Usuarios usuarios) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(usuarios);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Usuarios usuarios) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            usuarios = em.merge(usuarios);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = usuarios.getId();
                if (findUsuarios(id) == null) {
                    throw new NonexistentEntityException("The usuarios with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Usuarios usuarios;
            try {
                usuarios = em.getReference(Usuarios.class, id);
                usuarios.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The usuarios with id " + id + " no longer exists.", enfe);
            }
            em.remove(usuarios);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Usuarios> findUsuariosEntities() {
        return findUsuariosEntities(true, -1, -1);
    }

    public List<Usuarios> findUsuariosEntities(int maxResults, int firstResult) {
        return findUsuariosEntities(false, maxResults, firstResult);
    }

    private List<Usuarios> findUsuariosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Usuarios.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Usuarios findUsuarios(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Usuarios.class, id);
        } finally {
            em.close();
        }
    }

    public int getUsuariosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Usuarios> rt = cq.from(Usuarios.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
