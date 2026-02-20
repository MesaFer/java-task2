import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // ============================================================
        // === Задание 1: Массивы (Работа с парком машин) ===
        // ============================================================
        System.out.println("=== Задание 1: Массивы (Работа с парком машин) ===\n");

        CarPark carPark = new CarPark();
        carPark.createCarPark();

        System.out.println("Машины, выпущенные после 2015 года:");
        for (int i = 0; i < carPark.getCarYears().length; i++) {
            if (carPark.getCarYears()[i] > 2015) {
                System.out.println("  Машина #" + (i + 1) + ": " + carPark.getCarYears()[i] + " г.");
            }
        }
        System.out.println("\nСредний возраст авто: " + carPark.averageAge() + " лет");

        // ============================================================
        // === Задание 2: Коллекции (Управление моделями) ===
        // ============================================================
        System.out.println("\n=== Задание 2: Коллекции (Управление моделями) ===\n");

        ModelRepository modelRepo = new ModelRepository();
        List<CarModel> rawModels = modelRepo.findAll();

        System.out.println("Исходный список (с дубликатами):");
        rawModels.forEach(m -> System.out.println("  " + m));

        ModelService modelService = new ModelService(List.of(
                new KeywordReplacementRule("Tesla", "ELECTRO_CAR")
        ));

        List<CarModel> sorted = modelService.deduplicateAndSortDescending(rawModels);
        System.out.println("\nУникальные модели (обратный алфавитный порядок):");
        sorted.forEach(m -> System.out.println("  " + m));

        Set<CarModel> modelSet = modelService.toSortedSet(sorted);
        System.out.println("\nSet моделей: " + modelSet);

        List<CarModel> processed = modelService.applyReplacements(sorted);
        System.out.println("\nПосле замены (Tesla -> ELECTRO_CAR):");
        processed.forEach(m -> System.out.println("  " + m));

        // ============================================================
        // === Задание 3: Equals/HashCode (Сравнение автомобилей) ===
        // ============================================================
        System.out.println("\n=== Задание 3: Equals/HashCode (Сравнение автомобилей) ===\n");

        CarRepository carRepo = new CarRepository();
        List<Car> allCars = carRepo.findAll();

        System.out.println("Добавление машин в HashSet (включая дубликаты по VIN):");
        Set<Car> carSet = new HashSet<>();
        for (Car car : allCars) {
            boolean added = carSet.add(car);
            System.out.println("  " + car.getVin() + " " + car.getManufacturer() + " " + car.getModel()
                    + (added ? " — добавлено" : " — ДУБЛИКАТ, пропущено"));
        }
        System.out.println("\nРазмер HashSet: " + carSet.size() + " (из " + allCars.size() + " машин)");

        // Сортировка через Comparable (от новых к старым)
        List<Car> sortedCars = new ArrayList<>(carSet);
        Collections.sort(sortedCars);
        System.out.println("\nСортировка по году (от новых к старым):");
        sortedCars.forEach(c -> System.out.println("  " + c));

        // ============================================================
        // === Задание 4: Stream API (Анализ автопарка) ===
        // ============================================================
        System.out.println("\n=== Задание 4: Stream API (Анализ автопарка) ===\n");

        // Берём уникальные машины
        List<Car> uniqueCars = new ArrayList<>(carSet);
        CarService carService = new CarService();

        // Машины с пробегом < 50000 км
        List<Car> lowMileage = carService.filterByMileageLessThan(uniqueCars, 50000);
        System.out.println("Машины с пробегом < 50 000 км:");
        lowMileage.forEach(c -> System.out.println("  " + c));

        // Сортировка по цене (убывание)
        List<Car> byPrice = carService.sortByPriceDescending(uniqueCars);
        System.out.println("\nСортировка по цене (убывание):");
        byPrice.forEach(c -> System.out.println("  " + c));

        // Топ-3 самых дорогих
        List<Car> top3 = carService.topExpensive(uniqueCars, 3);
        System.out.println("\nТоп-3 самые дорогие машины:");
        top3.forEach(c -> System.out.println("  " + c));

        // Средний пробег
        OptionalDouble avgMileage = carService.averageMileage(uniqueCars);
        avgMileage.ifPresent(avg ->
                System.out.printf("\nСредний пробег: %.0f км%n", avg));

        // Группировка по производителю
        Map<String, List<Car>> byManufacturer = carService.groupByManufacturer(uniqueCars);
        System.out.println("\nГруппировка по производителю:");
        byManufacturer.forEach((manufacturer, cars) -> {
            System.out.println("  " + manufacturer + ":");
            cars.forEach(c -> System.out.println("    " + c));
        });

        // ============================================================
        // === Доп. задание: Автоцентр ===
        // ============================================================
        System.out.println("\n=== Доп. задание: Автоцентр ===\n");

        CarDealership dealership = new CarDealership();
        System.out.println("Заполнение автоцентра:");
        for (Car car : allCars) {
            dealership.addCar(car);
        }
        System.out.println("Всего в автоцентре: " + dealership.size() + " машин\n");

        // Поиск по производителю
        System.out.println("Машины Tesla:");
        dealership.findByManufacturer("Tesla").forEach(c -> System.out.println("  " + c));

        // Средняя цена ELECTRIC
        dealership.averagePriceByType(CarType.ELECTRIC).ifPresent(avg ->
                System.out.printf("\nСредняя цена электромобилей: %.2f руб.%n", avg));

        // Сортировка по году
        System.out.println("\nВсе машины (от новых к старым):");
        dealership.sortedByYearDescending().forEach(c -> System.out.println("  " + c));

        // Статистика
        System.out.println("\n--- Статистика ---");
        System.out.println("Количество по типам:");
        dealership.countByType().forEach((type, count) ->
                System.out.println("  " + type + ": " + count));
        dealership.oldestCar().ifPresent(c -> System.out.println("Самая старая: " + c));
        dealership.newestCar().ifPresent(c -> System.out.println("Самая новая:  " + c));

        // Интерактивное меню (запуск через аргумент --menu)
        if (args.length > 0 && args[0].equals("--menu")) {
            System.out.println("\n=== Запуск интерактивного меню автоцентра ===\n");
            DealershipMenu menu = new DealershipMenu(dealership);
            menu.run();
        } else {
            System.out.println("\nДля запуска интерактивного меню: java -cp out Main --menu");
        }
    }
}
