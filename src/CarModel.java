/**
 * Доменная сущность — модель автомобиля.
 * Инкапсулирует название и предоставляет поведение,
 * связанное с идентификацией типа модели.
 */
public record CarModel(String name) implements Comparable<CarModel> {

    public CarModel {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Model name must not be null or blank");
        }
    }

    /**
     * Проверяет, содержит ли название модели указанное ключевое слово (без учёта регистра).
     */
    public boolean containsKeyword(String keyword) {
        return name.toLowerCase().contains(keyword.toLowerCase());
    }

    /**
     * Возвращает новый CarModel с заменённым именем.
     * Immutable — оригинал не изменяется.
     */
    public CarModel withName(String newName) {
        return new CarModel(newName);
    }

    @Override
    public int compareTo(CarModel other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name;
    }
}
