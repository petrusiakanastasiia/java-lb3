import ua.exception.InvalidDataException;
import ua.model.Item;
import ua.util.FileLoader;
import ua.util.Utils;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Utils.logger.info("Програма стартувала.");

        System.out.println("=== 1. Зчитування даних з файлу ===");

        List<Item> items = FileLoader.loadItemsFromFile("items.csv");

        System.out.println("\nУспішно завантажено товарів: " + items.size());
        for (Item item : items) {
            System.out.println(item);
        }

        System.out.println("\n=== 2. Демонстрація Multi-catch та Finally ===");

        try {
            dangerousOperation();
        } catch (InvalidDataException | ArithmeticException e) {
            Utils.logger.severe("Спіймано помилку в блоці multi-catch: " + e.getMessage());
            System.out.println(">> Увага! Сталася помилка: " + e.getMessage());
        } finally {
            System.out.println(">> Цей блок виконується завжди (finally).");
        }

        Utils.logger.info("Програма завершила роботу.");
    }

    private static void dangerousOperation() {
        System.out.println("Виконується небезпечна операція...");
        System.out.println("Операція пройшла успішно (якщо ви бачите це повідомлення).");
    }
}