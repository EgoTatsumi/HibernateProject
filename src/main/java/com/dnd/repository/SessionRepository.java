package com.dnd.repository;

import com.dnd.entity.Session;
import com.dnd.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class SessionRepository extends GenericRepository<Session, Integer> {

    public SessionRepository() {
        super(Session.class);
    }

    /* Найти все сессии с информацией о кампании */
    public List<Session> findAllWithCompany() {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                            "SELECT s FROM Session s LEFT JOIN FETCH s.company ORDER BY s.date DESC",
                            Session.class)
                    .getResultList();
        }
    }

    /* Найти сессию по ID вместе с кампанией */
    public Optional<Session> findByIdWithCompany(int id) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Session> result = em.createQuery(
                            "SELECT s FROM Session s LEFT JOIN FETCH s.company WHERE s.id = :id",
                            Session.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
        }
    }
}