package com.dnd.repository;

import com.dnd.entity.Monster;
import com.dnd.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MonsterRepository extends GenericRepository<Monster, String> {

    public MonsterRepository() {
        super(Monster.class);
    }

    /* Поиск монстров по уровню опасности */
    public List<Monster> findByLevel(short level) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                            "SELECT m FROM Monster m WHERE m.level = :level ORDER BY m.name",
                            Monster.class)
                    .setParameter("level", level)
                    .getResultList();
        }
    }
}