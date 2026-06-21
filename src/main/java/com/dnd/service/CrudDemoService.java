package com.dnd.service;

import com.dnd.repository.*;
import com.dnd.entity.*;
import com.dnd.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * Демонстрация CRUD-операций через Hibernate Repository для D&D Игры.
 */
public class CrudDemoService {

    private final PersonRepository personRepo = new PersonRepository();
    private final MonsterRepository monsterRepo = new MonsterRepository();
    private final SessionRepository sessionRepo = new SessionRepository();
    private final FightRepository fightRepo = new FightRepository();
    private final CharacterClassRepository classRepo = new CharacterClassRepository();
    private final RaceRepository raceRepo = new RaceRepository();

    public void demoCreate() {
        printHeader("CREATE — Создание записей");

        // 1. Находим существующие справочники
        CharacterClass warrior = classRepo.findAll().stream().findFirst().orElseThrow();
        Race elf = raceRepo.findAll().stream().findFirst().orElseThrow();

        // 2. Создаем нового персонажа
        Person newHero = personRepo.save(new Person(warrior, elf, (short) 1, "Леголас"));
        System.out.printf("Создан персонаж: id=%d, имя=%s, уровень=%d%n",
                newHero.getId(), newHero.getName(), newHero.getLevel());

        // 3. Создаем нового монстра
        Monster dragon = monsterRepo.save(new Monster("Черный Дракон", (short) 95, (short) 14));
        System.out.printf("Создан монстр: имя='%s', уровень=%d, сила=%d%n",
                dragon.getName(), dragon.getLevel(), dragon.getStrength());

        printDivider();
    }

    public void demoRead() {
        printHeader("READ — Чтение данных");

        System.out.println("Все персонажи (с деталями):");
        List<Person> heroes = personRepo.findAllWithDetails();
        System.out.printf("     %-5s %-20s %-12s %-12s%n", "ID", "Имя", "Класс", "Раса");
        System.out.println("     " + "─".repeat(54));
        for (Person p : heroes) {
            System.out.printf("     %-5d %-20s %-12s %-12s%n",
                    p.getId(), p.getName(), p.getCharacterClass().getClassName(), p.getRace().getRaceName());
        }

        System.out.println("\nВсе монстры в бестиарии:");
        List<Monster> monsters = monsterRepo.findAll();
        System.out.printf("     %-22s %-10s %-10s%n", "Имя", "Уровень", "Сила");
        System.out.println("     " + "─".repeat(47));
        for (Monster m : monsters) {
            System.out.printf("     %-22s %-10d %-10d%n", m.getName(), m.getLevel(), m.getStrength());
        }

        System.out.println("\nПоиск персонажа по id=1:");
        personRepo.findByIdWithDetails(1).ifPresentOrElse(
                p -> System.out.printf("     Найден: %s, класс: %s%n", p.getName(), p.getCharacterClass().getClassName()),
                () -> System.out.println("     Не найден")
        );

        printDivider();
    }

    public void demoUpdate() {
        printHeader("UPDATE — Обновление данных");

        personRepo.findById(1).ifPresent(p -> {
            short oldLevel = p.getLevel();
            p.setLevel((short) (oldLevel + 1)); // Повышаем уровень персонажу
            Person updated = personRepo.update(p);
            System.out.printf("  Персонаж '%s' получил новый уровень! Уровень: %d → %d%n",
                    p.getName(), oldLevel, updated.getLevel());

            // Возвращаем обратно для чистоты тестов
            updated.setLevel(oldLevel);
            personRepo.update(updated);
        });

        printDivider();
    }

    public void demoDelete() {
        printHeader("DELETE — Удаление данных");

        Monster temp = monsterRepo.save(new Monster("Временный Слизень", (short) 2, (short) 1));
        System.out.printf("Создан временный монстр: '%s'%n", temp.getName());

        boolean deleted = monsterRepo.deleteById(temp.getName());
        System.out.printf(" Удалён монстр '%s' (успех=%b)%n", temp.getName(), deleted);

        boolean notFound = personRepo.deleteById(99999);
        System.out.printf(" Удаление несуществующего персонажа id=99999 (успех=%b)%n", notFound);

        printDivider();
    }

    public void demoTransaction() {
        printHeader("TRANSACTION — Логика схватки");

        System.out.println("Регистрация схватки: Персонаж ID=1 встречает Гоблина...");

        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Person person = em.find(Person.class, 1);
            Monster goblin = em.find(Monster.class, "Гоблин");

            if (person != null && goblin != null) {
                // Создаем запись боя с начальным статусом (например, 0 - идет бой)
                Fight fight = new Fight(goblin, person, (short) 0);
                em.persist(fight);
                System.out.println(" Транзакция: Инициализирован бой в таблице dnd_game.fight!");
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.printf(" Ошибка в транзакции: %s%n", e.getMessage());
        } finally {
            em.close();
        }

        printDivider();
    }

    public void runDemo() {
        demoRead();
        demoCreate();
        demoUpdate();
        demoDelete();
        demoTransaction();
    }

    public static void printHeader(String title) {
        System.out.println();
        System.out.println("╔" + "═".repeat(title.length() + 4) + "╗");
        System.out.println("║  " + title + "  ║");
        System.out.println("╚" + "═".repeat(title.length() + 4) + "╝");
    }

    public static void printDivider() {
        System.out.println("─".repeat(80));
    }
}