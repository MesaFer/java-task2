import java.util.Objects;

/**
 * Класс автомобиля.
 * equals/hashCode определяются только по VIN (задание 3).
 * Comparable — сортировка по году выпуска от новых к старым (задание 3).
 */
public class Car implements Comparable<Car> {

    private final String vin;
    private final String model;
    private final String manufacturer;
    private final int year;
    private final double mileage;
    private final double price;
    private final CarType type;

    public Car(String vin, String model, String manufacturer,
               int year, double mileage, double price, CarType type) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
        this.type = type;
    }

    // --- Геттеры ---

    public String getVin() {
        return vin;
    }

    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public double getMileage() {
        return mileage;
    }

    public double getPrice() {
        return price;
    }

    public CarType getType() {
        return type;
    }

    // --- equals / hashCode по VIN (задание 3) ---

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(vin, car.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    // --- Comparable: от новых к старым (задание 3) ---

    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.year, this.year);
    }

    // --- toString ---

    @Override
    public String toString() {
        return String.format("[%s] %s %s %d | %.0f км | %.2f руб. | %s",
                vin, manufacturer, model, year, mileage, price, type);
    }
}
