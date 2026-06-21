package com.dnd.util;

import com.dnd.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

public final class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private DataSeeder() {}

    public static void seed() {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // Проверяем, есть ли уже данные в базе (например, по классам персонажей)
            Long classesCount = em.createQuery("SELECT COUNT(c) FROM CharacterClass c", Long.class)
                    .getSingleResult();
            if (classesCount > 0) {
                tx.commit();
                log.info("Начальные данные D&D уже есть, заполнение пропущено");
                return;
            }

            // 1. Заполняем классы персонажей
            CharacterClass warrior = new CharacterClass("Воин");
            CharacterClass mage = new CharacterClass("Маг");
            CharacterClass rogue = new CharacterClass("Плут");
            CharacterClass cleric = new CharacterClass("Жрец");
            List.of(warrior, mage, rogue, cleric).forEach(em::persist);

            // 2. Заполняем расы
            Race human = new Race("Человек");
            Race elf = new Race("Эльф");
            Race dwarf = new Race("Дворф");
            Race halfling = new Race("Полурослик");
            List.of(human, elf, dwarf, halfling).forEach(em::persist);
            em.flush();

            // 3. Заполняем монстров (ID — это имя)
            Monster goblin = new Monster("Гоблин", (short) 10, (short) 1);
            Monster orc = new Monster("Орк", (short) 16, (short) 3);
            Monster beholder = new Monster("Бехолдер", (short) 45, (short) 13);
            Monster redDragon = new Monster("Красный Дракон", (short) 120, (short) 17);
            Monster lich = new Monster("Лич", (short) 70, (short) 20);
            List.of(goblin, orc, beholder, redDragon, lich).forEach(em::persist);

            // 4. Создаем игровые кампании
            Company strahd = new Company("Проклятие Страда", "Мрачное готическое фэнтези в Баровии");
            Company phandelver = new Company("Затерянные рудники Фандельвера", "Классическое стартовое приключение для новичков");
            Company avernus = new Company("Врата Балдура: Нисхождение в Авернус", "Эпическое путешествие в глубины Преисподней");
            List.of(strahd, phandelver, avernus).forEach(em::persist);

            // 5. Создаем персонажей игроков (привязываем классы и расы)
            Person herc = new Person(warrior, human, (short) 3, "Геркулес");
            Person elendil = new Person(mage, elf, (short) 4, "Элендил");
            Person thorin = new Person(warrior, dwarf, (short) 5, "Торин Дубощит");
            Person bilbo = new Person(rogue, halfling, (short) 2, "Бильбо Бэггинс");
            Person joxer = new Person(cleric, human, (short) 1, "Джоксер Могучий");
            List.of(herc, elendil, thorin, bilbo, joxer).forEach(em::persist);
            em.flush();

            // 6. Выдаем предметы персонажам
            em.persist(new Item(herc, (short) 10, "Длинный меч +1"));
            em.persist(new Item(elendil, (short) 2, "Посох Пылающей Дуги"));
            em.persist(new Item(thorin, (short) 15, "Тяжелый щит из мифрила"));
            em.persist(new Item(bilbo, (short) 1, "Кольцо невидимости"));

            // 7. Планируем игровые сессии
            OffsetDateTime baseDate = OffsetDateTime.of(2026, 5, 20, 18, 0, 0, 0, ZoneOffset.ofHours(3));
            Session session1 = new Session(strahd, "Вход в туманы Баровии и встреча с цыганами Вистани.", "ул. Кренкеля, д. 12", baseDate.plusDays(1));
            Session session2 = new Session(phandelver, "Засада гоблинов на Тракте Высокой Дороги.", "пр. Мира, д. 45", baseDate.plusDays(2));
            Session session3 = new Session(avernus, "Падение города Эльтурель в реку Стикс.", "ул. Ленина, д. 8", baseDate.plusDays(3));
            List.of(session1, session2, session3).forEach(em::persist);
            em.flush();

            // 8. Заполняем таблицы связей (Участие в кампаниях, Схватки, Учет монстров на сессиях)
            em.persist(new Participation(strahd, herc));
            em.persist(new Participation(strahd, elendil));
            em.persist(new Participation(phandelver, thorin));
            em.persist(new Participation(phandelver, bilbo));

            // Схватки во время приключений (fight_status: 1 - победа, 2 - побег, 3 - поражение)
            em.persist(new Fight(goblin, bilbo, (short) 1));
            em.persist(new Fight(orc, thorin, (short) 1));
            em.persist(new Fight(redDragon, herc, (short) 2));

            // Учет монстров на конкретных сессиях (life_status: 1 - жив, 2 - мертв)
            em.persist(new AccountingMonsters(session2, goblin, (short) 5, (short) 2)); // Гоблин на сессии 2 мертв, оставил 5 обид
            em.persist(new AccountingMonsters(session1, orc, (short) 0, (short) 1));    // Орк на сессии 1 жив

            tx.commit();
            log.info("Начальные данные для D&D Hibernate центра успешно добавлены");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}