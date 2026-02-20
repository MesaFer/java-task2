import java.util.*;

/**
 * Интерактивное меню автоцентра (доп. задание **).
 * Позволяет вызывать методы CarDealership через Scanner.
 */
public class DealershipMenu {

    private final CarDealership dealership;
    private final Scanner scanner;

    public DealershipMenu(CarDealership dealership) {
        this.dealership = dealership;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Запускает интерактивное меню.
     */
    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addCar();
                case "2" -> showAllCars();
                case "3" -> findByManufacturer();
                case "4" -> averagePriceByType();
                case "5" -> sortedByYear();
                case "6" -> statistics();
                case "0" -> running = false;
                default -> System.out.println("Неверный ввод. Попробуйте снова.");
            }
            System.out.println();
        }
        System.out.println("Выход из меню автоцентра.");
    }

    private void printMenu() {
        System.out.println("=== МЕНЮ АВТОЦЕНТРА ===");
        System.out.println("1. Добавить машину");
        System.out.println("2. Показать все машины");
        System.out.println("3. Найти по производителю");
        System.out.println("4. Средняя цена по типу");
        System.out.println("5. Сортировка по году (новые → старые)");
        System.out.println("6. Статистика");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private void addCar() {
        System.out.print("VIN: ");
        String vin = scanner.nextLine().trim();
        System.out.print("Модель: ");
        String model = scanner.nextLine().trim();
        System.out.print("Производитель: ");
        String manufacturer = scanner.nextLine().trim();
        System.out.print("Год выпуска: ");
        int year = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Пробег (км): ");
        double mileage = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Цена (руб.): ");
        double price = Double.parseDouble(scanner.nextLine().trim());
        System.out.println("Тип (" + Arrays.toString(CarType.values()) + "): ");
        CarType type = CarType.valueOf(scanner.nextLine().trim().toUpperCase());

        Car car = new Car(vin, model, manufacturer, year, mileage, price, type);
        boolean added = dealership.addCar(car);
        System.out.println(added ? "Машина добавлена." : "Не удалось добавить (дубликат VIN).");
    }

    private void showAllCars() {
        List<Car> all = dealership.getAllCars();
        if (all.isEmpty()) {
            System.out.println("Автоцентр пуст.");
            return;
        }
        all.forEach(System.out::println);
    }

    private void findByManufacturer() {
        System.out.print("Введите производителя: ");
        String manufacturer = scanner.nextLine().trim();
        List<Car> result = dealership.findByManufacturer(manufacturer);
        if (result.isEmpty()) {
            System.out.println("Машины производителя \"" + manufacturer + "\" не найдены.");
        } else {
            result.forEach(System.out::println);
        }
    }

    private void averagePriceByType() {
        System.out.println("Типы: " + Arrays.toString(CarType.values()));
        System.out.print("Введите тип (SEDAN, SUV, ELECTRIC и т.д.): ");
        CarType type = CarType.valueOf(scanner.nextLine().trim().toUpperCase());
        OptionalDouble avg = dealership.averagePriceByType(type);
        if (avg.isPresent()) {
            System.out.printf("Средняя цена %s: %.2f руб.%n", type, avg.getAsDouble());
        } else {
            System.out.println("Машин типа " + type + " нет.");
        }
    }

    private void sortedByYear() {
        List<Car> sorted = dealership.sortedByYearDescending();
        if (sorted.isEmpty()) {
            System.out.println("Автоцентр пуст.");
            return;
        }
        sorted.forEach(System.out::println);
    }

    private void statistics() {
        System.out.println("--- Статистика автоцентра ---");
        System.out.println("Всего машин: " + dealership.size());

        System.out.println("\nКоличество по типам:");
        dealership.countByType().forEach((type, count) ->
                System.out.println("  " + type + ": " + count));

        dealership.oldestCar().ifPresent(c ->
                System.out.println("\nСамая старая: " + c));
        dealership.newestCar().ifPresent(c ->
                System.out.println("Самая новая:  " + c));
    }
}
