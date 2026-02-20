import java.util.List;
import java.util.ArrayList;

/**
 * Источник данных — предоставляет список автомобилей.
 * Содержит тестовые данные, включая дубликаты по VIN (задание 3).
 */
public class CarRepository {

    public List<Car> findAll() {
        List<Car> cars = new ArrayList<>();

        cars.add(new Car("VIN001", "Camry", "Toyota", 2023, 15000, 3500000, CarType.SEDAN));
        cars.add(new Car("VIN002", "X5", "BMW", 2022, 30000, 6500000, CarType.SUV));
        cars.add(new Car("VIN003", "Model 3", "Tesla", 2024, 5000, 5000000, CarType.ELECTRIC));
        cars.add(new Car("VIN004", "Civic", "Honda", 2020, 60000, 2200000, CarType.SEDAN));
        cars.add(new Car("VIN005", "GLE", "Mercedes", 2021, 45000, 7000000, CarType.SUV));
        cars.add(new Car("VIN006", "Model S", "Tesla", 2023, 12000, 8000000, CarType.ELECTRIC));
        cars.add(new Car("VIN007", "A4", "Audi", 2019, 80000, 2800000, CarType.SEDAN));
        cars.add(new Car("VIN008", "Mustang", "Ford", 2022, 25000, 4500000, CarType.COUPE));
        cars.add(new Car("VIN009", "RAV4", "Toyota", 2021, 35000, 3200000, CarType.SUV));
        cars.add(new Car("VIN010", "Model Y", "Tesla", 2024, 3000, 5500000, CarType.ELECTRIC));

        // Дубликаты по VIN (для проверки HashSet, задание 3)
        cars.add(new Car("VIN001", "Camry", "Toyota", 2023, 15000, 3500000, CarType.SEDAN));
        cars.add(new Car("VIN003", "Model 3", "Tesla", 2024, 5000, 5000000, CarType.ELECTRIC));

        return cars;
    }
}
