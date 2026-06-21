package com.dnd.service;

import com.dnd.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Примеры бизнес-запросов на JPQL для D&D игрового центра.
 */
public class BusinessQueryService {

    // 1. Количество схваток по монстрам
    public void fightsByMonster() {
        printHeader("Количество схваток по монстрам");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT f.monster.name,
                           COUNT(f),
                           AVG(CAST(f.fightStatus AS double))
                    FROM Fight f
                    GROUP BY f.monster.name
                    ORDER BY COUNT(f) DESC
                    """, Object[].class).getResultList();

            System.out.printf("%-22s %-12s %-15s%n", "Монстр", "Схваток", "Ср. Статус");
            System.out.println("-".repeat(50));
            for (Object[] row : results) {
                System.out.printf("%-22s %-12d %-15.1f%n", row[0], (long) row[1], (double) row[2]);
            }
        }
        printDivider();
    }

    // 2. Статистика уровней по расам персонажей
    public void raceLevelStatistics() {
        printHeader("Статистика уровней по расам");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT p.race.raceName,
                           COUNT(p),
                           MIN(p.level),
                           MAX(p.level),
                           AVG(CAST(p.level AS double))
                    FROM Person p
                    GROUP BY p.race.raceName
                    ORDER BY COUNT(p) DESC
                    """, Object[].class).getResultList();

            System.out.printf("%-16s %-10s %-8s %-8s %-10s%n", "Раса", "Героев", "Мин.Лвл", "Макс.Лвл", "Ср. Уровень");
            System.out.println("-".repeat(55));
            for (Object[] row : results) {
                System.out.printf("%-16s %-10d %-8d %-8d %-10.1f%n",
                        row[0], (long) row[1], (short) row[2], (short) row[3], (double) row[4]);
            }
        }
        printDivider();
    }

    // 3. Топ-3 самых высокоуровневых персонажей
    public void topHighLevelCharacters() {
        printHeader("Топ-3 сильнейших героев");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT p.name, p.characterClass.className, p.level
                    FROM Person p
                    ORDER BY p.level DESC
                    """, Object[].class)
                    .setMaxResults(3)
                    .getResultList();

            System.out.printf("%-20s %-15s %-10s%n", "Имя персонажа", "Класс", "Уровень");
            System.out.println("-".repeat(45));
            for (Object[] row : results) {
                System.out.printf("%-20s %-15s %-10d%n", row[0], row[1], (short) row[2]);
            }
        }
        printDivider();
    }

    // 4. Персонажи и количество их магических предметов
    public void charactersWithItemCount() {
        printHeader("Персонажи и количество предметов");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT p.name, p.level, (SELECT COUNT(i) FROM Item i WHERE i.person = p)
                    FROM Person p
                    ORDER BY (SELECT COUNT(i) FROM Item i WHERE i.person = p) DESC
                    """, Object[].class).getResultList();

            System.out.printf("%-22s %-12s %-10s%n", "Имя персонажа", "Уровень", "Предметов");
            System.out.println("-".repeat(45));
            for (Object[] row : results) {
                System.out.printf("%-22s %-12d %-10d%n", row[0], (short) row[1], (long) row[2]);
            }
        }
        printDivider();
    }

    // 5. Список запланированных сессий с деталями кампании
    public void sessionsWithDetails() {
        printHeader("Расписание сессий по кампаниям");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT s.company.title, s.address, s.date, s.content
                    FROM Session s
                    ORDER BY s.date
                    """, Object[].class).getResultList();

            System.out.printf("%-25s %-20s %-25s%n", "Кампания", "Адрес проведения", "Дата сессии");
            System.out.println("-".repeat(70));
            for (Object[] row : results) {
                System.out.printf("%-25s %-20s %-25s%n", row[0], row[1], row[2]);
                System.out.printf("  > Сюжет: %s%n%n", row[3]);
            }
        }
        printDivider();
    }

    // 6. Популярность классов персонажей в схватках
    public void classPopularityInFights() {
        printHeader("Участие классов в битвах");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT f.person.characterClass.className, COUNT(f)
                    FROM Fight f
                    GROUP BY f.person.characterClass.className
                    ORDER BY COUNT(f) DESC
                    """, Object[].class).getResultList();

            System.out.printf("%-20s %-10s%n", "Класс", "Схваток");
            System.out.println("-".repeat(30));
            for (Object[] row : results) {
                System.out.printf("%-20s %-10d%n", row[0], (long) row[1]);
            }
        }
        printDivider();
    }

    // 7. Средняя сила монстров, напавших на сессиях
    public void avgMonsterStrengthBySession() {
        printHeader("Средняя сила монстров на сессиях");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT am.session.id,
                           am.session.company.title,
                           COUNT(am),
                           AVG(CAST(am.monster.strength AS double))
                    FROM AccountingMonsters am
                    GROUP BY am.session.id, am.session.company.title
                    ORDER BY am.session.id
                    """, Object[].class).getResultList();

            System.out.printf("%-8s %-25s %-12s %-15s%n", "ID Сесс", "Кампания", "Видов", "Ср. Сила");
            System.out.println("-".repeat(60));
            for (Object[] row : results) {
                System.out.printf("%-8d %-25s %-12d %-15.1f%n", row[0], row[1], (long) row[2], (double) row[3]);
            }
        }
        printDivider();
    }

    // 8. Персонажи-одиночки (не участвующие ни в одной кампании)
    public void lonelyCharactersWithoutCompanies() {
        printHeader("Персонажи вне игровых кампаний");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT p.name, p.characterClass.className
                    FROM Person p
                    WHERE p NOT IN (SELECT pt.person FROM Participation pt)
                    ORDER BY p.name
                    """, Object[].class).getResultList();

            System.out.printf("%-25s %-25s%n", "Имя героя", "Класс");
            System.out.println("-".repeat(50));
            if (results.isEmpty()) {
                System.out.println("  (все персонажи задействованы в кампаниях)");
            }
            for (Object[] row : results) {
                System.out.printf("%-25s %-25s%n", row[0], row[1]);
            }
        }
        printDivider();
    }

    // 9. Список монстров, которых еще не задействовали на сессиях
    public void unusedMonstersForSessions() {
        printHeader("Незадействованные в сессиях монстры");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT m.name, m.level, m.strength
                    FROM Monster m
                    WHERE m.name NOT IN (SELECT am.id.monsterName FROM AccountingMonsters am)
                    ORDER BY m.level DESC
                    """, Object[].class).getResultList();

            System.out.printf("%-22s %-10s %-10s%n", "Имя монстра", "Уровень", "Сила");
            System.out.println("-".repeat(42));
            for (Object[] row : results) {
                System.out.printf("%-22s %-10d %-10d%n", row[0], (short) row[1], (short) row[2]);
            }
            System.out.printf("В резерве монстров: %d%n", results.size());
        }
        printDivider();
    }

    // 10. Общая статистика кампаний: название, количество сессий и участников
    public void companyStatistics() {
        printHeader("Общая статистика игровых кампаний");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT c.title,
                           (SELECT COUNT(s) FROM Session s WHERE s.company = c),
                           (SELECT COUNT(p) FROM Participation p WHERE p.company = c)
                    FROM Company c
                    ORDER BY c.title
                    """, Object[].class).getResultList();

            System.out.printf("%-30s %-10s %-10s%n", "Кампания", "Сессий", "Игроков");
            System.out.println("-".repeat(50));
            for (Object[] row : results) {
                System.out.printf("%-30s %-10d %-10d%n", row[0], (long) row[1], (long) row[2]);
            }
        }
        printDivider();
    }

    public void runQueries() {
        fightsByMonster();
        raceLevelStatistics();
        topHighLevelCharacters();
        charactersWithItemCount();
        sessionsWithDetails();
        classPopularityInFights();
        avgMonsterStrengthBySession();
        lonelyCharactersWithoutCompanies();
        unusedMonstersForSessions();
        companyStatistics();
    }

    private void printHeader(String title) {
        System.out.println("\n>>> " + title.toUpperCase());
    }

    private void printDivider() {
        System.out.println("=".repeat(60));
    }
}