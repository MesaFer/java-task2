import java.util.*;
import java.util.stream.Collectors;

/**
 * Автоцентр — содержит список автомобилей и методы управления (доп. задание).
 * Проверяет дубликаты по VIN при добавлении.
 */
public class CarDealership {

    private final List<Car> cars = new ArrayList<>();

    /**
     * Добавляет машину, если дубликата по VIN нет.
     * @return true — машина добавлена, false — дубликат
     */
    public boolean addCar(Car car) {
        if (cars.contains(car)) {
            System.out.println("  Дубликат VIN: " + car.getVin() + " — не добавлено.");
            return false;
        }
        cars.add(car);
        return true;
    }

    /**
     * Возвращает неизменяемый список всех машин.
     */
    public List<Car> getAllCars() {
        return Collections.unmodifiableList(cars);
    }

    /**
     * Находит все машины указанного производителя (Stream).
     */
    public List<Car> findByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    /**
     * Средняя цена машин определённого типа.
     */
    public OptionalDouble averagePriceByType(CarType type) {
        return cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average();
    }

    /**
     * Список машин, отсортированных по году выпуска (от новых к старым).
     */
    public List<Car> sortedByYearDescending() {
        return cars.stream()
                .sorted()   // использует Comparable<Car> — от новых к старым
                .collect(Collectors.toList());
    }

    // --- Статистика (доп. задание **) ---

    /**
     * Количество машин каждого типа.
     */
    public Map<CarType, Long> countByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    /**
     * Самая старая машина (минимальный год).
     */
    public Optional<Car> oldestCar() {
        return cars.stream()
                .min(Comparator.comparingInt(Car::getYear));
    }

    /**
     * Самая новая машина (максимальный год).
     */
    public Optional<Car> newestCar() {
        return cars.stream()
                .max(Comparator.comparingInt(Car::getYear));
    }

    /**
     * Количество машин в автоцентре.
     */
    public int size() {
        return cars.size();
    }
}
