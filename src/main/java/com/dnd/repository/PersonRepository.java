package com.dnd.repository;

import com.dnd.entity.Person;
import com.dnd.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class PersonRepository extends GenericRepository<Person, Integer> {

    public PersonRepository() {
        super(Person.class);
    }

    /* Получить всех персонажей с их расами и классами за 1 запрос */
    public List<Person> findAllWithDetails() {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery(
                            "SELECT p FROM Person p " +
                                    "JOIN FETCH p.characterClass " +
                                    "JOIN FETCH p.race " +
                                    "ORDER BY p.id", Person.class)
                    .getResultList();
        }
    }

    /* Найти одного персонажа с расой и классом */
    public Optional<Person> findByIdWithDetails(int id) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Person> result = em.createQuery(
                            "SELECT p FROM Person p " +
                                    "JOIN FETCH p.characterClass " +
                                    "JOIN FETCH p.race " +
                                    "WHERE p.id = :id", Person.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
        }
    }
}