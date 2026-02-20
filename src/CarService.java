import java.util.*;
import java.util.stream.Collectors;

/**
 * Сервис бизнес-логики для работы с автомобилями.
 * Использует Stream API (задание 4).
 */
public class CarService {

    /**
     * Фильтрует машины с пробегом менее указанного значения.
     */
    public List<Car> filterByMileageLessThan(List<Car> cars, double maxMileage) {
        return cars.stream()
                .filter(c -> c.getMileage() < maxMileage)
                .collect(Collectors.toList());
    }

    /**
     * Сортирует машины по цене по убыванию.
     */
    public List<Car> sortByPriceDescending(List<Car> cars) {
        return cars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Возвращает топ-N самых дорогих машин.
     */
    public List<Car> topExpensive(List<Car> cars, int n) {
        return cars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Считает средний пробег всех машин.
     */
    public OptionalDouble averageMileage(List<Car> cars) {
        return cars.stream()
                .mapToDouble(Car::getMileage)
                .average();
    }

    /**
     * Группирует машины по производителю.
     */
    public Map<String, List<Car>> groupByManufacturer(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
    }
}
