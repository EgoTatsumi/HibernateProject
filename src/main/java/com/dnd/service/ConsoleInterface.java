package com.dnd.service;

import com.dnd.entity.*;
import com.dnd.repository.*;
import java.util.List;
import java.util.Scanner;

public class ConsoleInterface {

    private final PersonRepository personRepo = new PersonRepository();
    private final MonsterRepository monsterRepo = new MonsterRepository();
    private final SessionRepository sessionRepo = new SessionRepository();
    private final CharacterClassRepository classRepo = new CharacterClassRepository();
    private final RaceRepository raceRepo = new RaceRepository();

    private final GenericRepository<Company, Integer> companyRepo = new GenericRepository<>(Company.class);
    private final GenericRepository<Item, Integer> itemRepo = new GenericRepository<>(Item.class);

    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== D&D ИГРОВОЙ ЦЕНТР ===");
            System.out.println("1. Управление сущностями (CRUD)");
            System.out.println("2. Бизнес-запросы (Аналитика)");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> showCrudMenu();
                case "2" -> showBusinessQueriesMenu();
                case "0" -> {
                    running = false;
                    System.out.println("Завершение работы...");
                }
                default -> System.out.println("Ошибка ввода. Повторите.");
            }
        }
    }

    private void showCrudMenu() {
        boolean inCrud = true;
        while (inCrud) {
            System.out.println("\n--- РАБОТА С СУЩНОСТЯМИ ---");
            System.out.println("1. Персонажи (Герои)");
            System.out.println("2. Монстры (Бестиарий)");
            System.out.println("3. Кампании (Приключения)");
            System.out.println("4. Игровые Сессии");
            System.out.println("5. Магические Предметы");
            System.out.println("0. Назад");
            System.out.print("Выбор категории: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> personCrudSubMenu();
                case "2" -> monsterCrudSubMenu();
                case "3" -> companyCrudSubMenu();
                case "4" -> sessionCrudSubMenu();
                case "5" -> itemCrudSubMenu();
                case "0" -> inCrud = false;
                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    // === ПЕРСОНАЖИ ===
    private void personCrudSubMenu() {
        System.out.println("\n[Герои] 1.Список | 2.Создать | 3.Уровень | 4.Удалить");
        System.out.print("Действие: ");
        switch (scanner.nextLine()) {
            case "1" -> printAllCharacters();
            case "2" -> createCharacter();
            case "3" -> updateCharacterLevel();
            case "4" -> deleteCharacter();
        }
    }

    private void printAllCharacters() {
        System.out.println("\nID | Имя | Класс | Раса");
        List<Person> heroes = personRepo.findAllWithDetails();
        for (Person p : heroes) {
            System.out.printf("%d | %s | %s | %s%n",
                    p.getId(), p.getName(), p.getCharacterClass().getClassName(), p.getRace().getRaceName());
        }
    }

    private void createCharacter() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Уровень: ");
        short level = Short.parseShort(scanner.nextLine());
        CharacterClass cc = classRepo.findAll().stream().findFirst().orElseThrow();
        Race r = raceRepo.findAll().stream().findFirst().orElseThrow();
        Person p = personRepo.save(new Person(cc, r, level, name));
        System.out.println("Создан герой с ID: " + p.getId());
    }

    private void updateCharacterLevel() {
        System.out.print("ID героя: ");
        int id = Integer.parseInt(scanner.nextLine());
        personRepo.findById(id).ifPresentOrElse(p -> {
            System.out.print("Новый уровень: ");
            p.setLevel(Short.parseShort(scanner.nextLine()));
            personRepo.update(p);
            System.out.println("Уровень изменен.");
        }, () -> System.out.println("Не найден."));
    }

    private void deleteCharacter() {
        System.out.print("ID для удаления: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (personRepo.deleteById(id)) System.out.println("Удален.");
        else System.out.println("Не найден.");
    }

    // === МОНСТРЫ ===
    private void monsterCrudSubMenu() {
        System.out.println("\n[Бестиарий] 1.Список | 2.Добавить | 3.Сила | 4.Удалить");
        System.out.print("Действие: ");
        switch (scanner.nextLine()) {
            case "1" -> printAllMonsters();
            case "2" -> createMonster();
            case "3" -> updateMonster();
            case "4" -> deleteMonster();
        }
    }

    private void printAllMonsters() {
        System.out.println("\nИмя | Уровень | Сила");
        List<Monster> monsters = monsterRepo.findAll();
        for (Monster m : monsters) {
            System.out.printf("%s | %d | %d%n", m.getName(), m.getLevel(), m.getStrength());
        }
    }

    private void createMonster() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Уровень опасности: ");
        short lvl = Short.parseShort(scanner.nextLine());
        System.out.print("Сила: ");
        short str = Short.parseShort(scanner.nextLine());
        monsterRepo.save(new Monster(name, str, lvl));
        System.out.println("Монстр добавлен.");
    }

    private void updateMonster() {
        System.out.print("Имя монстра: ");
        String name = scanner.nextLine();
        monsterRepo.findById(name).ifPresentOrElse(m -> {
            System.out.print("Новая сила: ");
            m.setStrength(Short.parseShort(scanner.nextLine()));
            monsterRepo.update(m);
            System.out.println("Обновлено.");
        }, () -> System.out.println("Не найден."));
    }

    private void deleteMonster() {
        System.out.print("Имя для удаления: ");
        String name = scanner.nextLine();
        if (monsterRepo.deleteById(name)) System.out.println("Удален.");
        else System.out.println("Не найден.");
    }

    // === КАМПАНИИ ===
    private void companyCrudSubMenu() {
        System.out.println("\n[Приключения] 1.Список | 2.Создать | 3.Сеттинг | 4.Удалить");
        System.out.print("Действие: ");
        switch (scanner.nextLine()) {
            case "1" -> printAllCompanies();
            case "2" -> createCompany();
            case "3" -> updateCompany();
            case "4" -> deleteCompany();
        }
    }

    private void printAllCompanies() {
        System.out.println("\nID | Название кампании");
        List<Company> companies = companyRepo.findAll();
        for (Company c : companies) {
            System.out.printf("%d | %s%n", c.getId(), c.getTitle());
        }
    }

    private void createCompany() {
        System.out.print("Название: ");
        String title = scanner.nextLine();
        System.out.print("Сеттинг: ");
        String setting = scanner.nextLine();
        Company c = companyRepo.save(new Company(title, setting));
        System.out.println("Кампания создана. ID: " + c.getId());
    }

    private void updateCompany() {
        System.out.print("ID кампании: ");
        int id = Integer.parseInt(scanner.nextLine());
        companyRepo.findById(id).ifPresentOrElse(c -> {
            System.out.print("Новое описание сеттинга: ");
            c.setSetting(scanner.nextLine());
            companyRepo.update(c);
            System.out.println("Изменено.");
        }, () -> System.out.println("Не найдена."));
    }

    private void deleteCompany() {
        System.out.print("ID для удаления: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (companyRepo.deleteById(id)) System.out.println("Удалена.");
        else System.out.println("Не найдена.");
    }

    // === СЕССИИ ===
    private void sessionCrudSubMenu() {
        System.out.println("\n[Сессии] 1.Список | 2.Назначить | 3.Перенести | 4.Отменить");
        System.out.print("Действие: ");
        switch (scanner.nextLine()) {
            case "1" -> printAllSessions();
            case "2" -> createSession();
            case "3" -> updateSession();
            case "4" -> deleteSession();
        }
    }

    private void printAllSessions() {
        System.out.println("\nID | Локация | Дата");
        List<Session> sessions = sessionRepo.findAll();
        for (Session s : sessions) {
            System.out.printf("%d | %s | %s%n", s.getId(), s.getAddress(), s.getDate());
        }
    }

    private void createSession() {
        System.out.print("Адрес проведения: ");
        String addr = scanner.nextLine();
        System.out.print("Описание: ");
        String content = scanner.nextLine();
        Company comp = companyRepo.findAll().stream().findFirst().orElseThrow();
        Session s = sessionRepo.save(new Session(comp, content, addr, java.time.OffsetDateTime.now().plusDays(7)));
        System.out.println("Сессия добавлена. ID: " + s.getId());
    }

    private void updateSession() {
        System.out.print("ID сессии: ");
        int id = Integer.parseInt(scanner.nextLine());
        sessionRepo.findById(id).ifPresentOrElse(s -> {
            System.out.print("Новый адрес: ");
            s.setAddress(scanner.nextLine());
            sessionRepo.update(s);
            System.out.println("Адрес перенесен.");
        }, () -> System.out.println("Не найдена."));
    }

    private void deleteSession() {
        System.out.print("ID для удаления: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (sessionRepo.deleteById(id)) System.out.println("Отменена.");
        else System.out.println("Не найдена.");
    }

    // === ПРЕДМЕТЫ ===
    private void itemCrudSubMenu() {
        System.out.println("\n[Инвентарь] 1.Список | 2.Выдать | 3.Свойства | 4.Удалить");
        System.out.print("Действие: ");
        switch (scanner.nextLine()) {
            case "1" -> printAllItems();
            case "2" -> createItem();
            case "3" -> updateItem();
            case "4" -> deleteItem();
        }
    }

    private void printAllItems() {
        System.out.println("\nID | Свойства артефакта | Вес");
        List<Item> items = itemRepo.findAll();
        for (Item i : items) {
            System.out.printf("%d | %s | %d%n", i.getId(), i.getMagicProperties(), i.getWeight());
        }
    }

    private void createItem() {
        System.out.print("Описание артефакта: ");
        String prop = scanner.nextLine();
        System.out.print("Вес: ");
        short weight = Short.parseShort(scanner.nextLine());
        Person owner = personRepo.findAll().stream().findFirst().orElseThrow();
        Item i = itemRepo.save(new Item(owner, weight, prop));
        System.out.println("Предмет выдан персонажу: " + owner.getName());
    }

    private void updateItem() {
        System.out.print("ID артефакта: ");
        int id = Integer.parseInt(scanner.nextLine());
        itemRepo.findById(id).ifPresentOrElse(i -> {
            System.out.print("Новые свойства: ");
            i.setMagicProperties(scanner.nextLine());
            itemRepo.update(i);
            System.out.println("Изменено.");
        }, () -> System.out.println("Не найден."));
    }

    private void deleteItem() {
        System.out.print("ID для удаления: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (itemRepo.deleteById(id)) System.out.println("Уничтожен.");
        else System.out.println("Не найден.");
    }

    // === АНАЛИТИКА ===
    private void showBusinessQueriesMenu() {
        boolean inQueries = true;
        while (inQueries) {
            System.out.println("\n--- АНАЛИТИКА JPQL ---");
            System.out.println("1. Статистика схваток по монстрам");
            System.out.println("2. Распределение уровней по расам");
            System.out.println("3. Топ-3 сильнейших героев");
            System.out.println("4. Предметы у персонажей");
            System.out.println("5. Сюжетные сессии по кампаниям");
            System.out.println("6. Эффективность классов в битвах");
            System.out.println("7. Сила существ на сессиях");
            System.out.println("8. Персонажи без активных кампаний");
            System.out.println("9. Резервные монстры");
            System.out.println("10. Итоги по игровым кампаниям");
            System.out.println("0. Назад");
            System.out.print("Номер запроса: ");

            String choice = scanner.nextLine();
            BusinessQueryService queryService = new BusinessQueryService();
            switch (choice) {
                case "1" -> queryService.fightsByMonster();
                case "2" -> queryService.raceLevelStatistics();
                case "3" -> queryService.topHighLevelCharacters();
                case "4" -> queryService.charactersWithItemCount();
                case "5" -> queryService.sessionsWithDetails();
                case "6" -> queryService.classPopularityInFights();
                case "7" -> queryService.avgMonsterStrengthBySession();
                case "8" -> queryService.lonelyCharactersWithoutCompanies();
                case "9" -> queryService.unusedMonstersForSessions();
                case "10" -> queryService.companyStatistics();
                case "0" -> inQueries = false;
                default -> System.out.println("Неверный выбор.");
            }
        }
    }
}