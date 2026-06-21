package com.dnd;

import com.dnd.service.ConsoleInterface;
import com.dnd.util.DataSeeder;
import com.dnd.util.HibernateUtil;

/**
 * Запуск: mvn compile exec:java
 */
public class Main {

    public static void main(String[] args) {
        try {
            // Инициализация EntityManagerFactory (аналог ConnectionManager.init())
            HibernateUtil.getEntityManagerFactory();

            // Наполнение базы стартовыми D&D данными, если она пуста
            DataSeeder.seed();
            System.out.println("Hibernate инициализирован, D&D схема проверена и заполнена\n");

            // Запуск интерактивного консольного интерфейса приложения (CRUD + 10 бизнес-запросов)
            ConsoleInterface ui = new ConsoleInterface();
            ui.start();

        } catch (Exception e) {
            System.err.println("Ошибка во время работы приложения: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Обязательное закрытие фабрики менеджера сущностей при выходе из меню
            HibernateUtil.close();
            System.out.println("\nEntityManagerFactory закрыт. Сессия завершена. Готово.");
        }
    }
}