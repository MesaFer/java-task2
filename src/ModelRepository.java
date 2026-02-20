import java.util.List;

/**
 * Источник данных — предоставляет список моделей.
 * Изолирует происхождение данных от бизнес-логики.
 * В реальном проекте данные приходили бы из БД или API.
 */
public class ModelRepository {

    public List<CarModel> findAll() {
        return List.of(
                new CarModel("Toyota Camry"),
                new CarModel("BMW X5"),
                new CarModel("Tesla Model 3"),
                new CarModel("Honda Civic"),
                new CarModel("Toyota Camry"),       // дубликат
                new CarModel("Mercedes GLE"),
                new CarModel("Tesla Model S"),
                new CarModel("BMW X5"),              // дубликат
                new CarModel("Audi A4"),
                new CarModel("Honda Civic"),         // дубликат
                new CarModel("Tesla Model Y"),
                new CarModel("Ford Mustang"),
                new CarModel("Audi A4"),             // дубликат
                new CarModel("Toyota Camry")         // дубликат
        );
    }
}
