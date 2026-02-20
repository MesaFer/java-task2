/**
 * Стратегия замены модели.
 * Функциональный интерфейс: можно использовать как лямбду.
 */
@FunctionalInterface
public interface ModelReplacementRule {

    /**
     * Применяет правило к модели.
     * Возвращает заменённую модель или оригинал, если правило не применимо.
     */
    CarModel apply(CarModel model);
}
