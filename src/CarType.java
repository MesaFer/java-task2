/**
 * Тип автомобиля.
 * Используется для классификации машин в автоцентре.
 */
public enum CarType {
    SEDAN("Седан"),
    SUV("Внедорожник"),
    ELECTRIC("Электромобиль"),
    HATCHBACK("Хэтчбек"),
    COUPE("Купе"),
    TRUCK("Грузовик");

    private final String displayName;

    CarType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
