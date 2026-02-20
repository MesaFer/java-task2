import java.util.*;
import java.util.stream.Collectors;

/**
 * Сервис бизнес-логики для работы с моделями.
 * Каждый метод — одна ответственность (SRP).
 * Использует Stream API для потоковой обработки без промежуточных переменных.
 */
public class ModelService {

    private final List<ModelReplacementRule> rules;

    public ModelService(List<ModelReplacementRule> rules) {
        this.rules = rules;
    }

    /**
     * Удаляет дубликаты и сортирует в обратном алфавитном порядке.
     */
    public List<CarModel> deduplicateAndSortDescending(List<CarModel> models) {
        return models.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    /**
     * Сохраняет модели в TreeSet с обратным порядком.
     */
    public Set<CarModel> toSortedSet(List<CarModel> models) {
        TreeSet<CarModel> set = new TreeSet<>(Comparator.reverseOrder());
        set.addAll(models);
        return Collections.unmodifiableSet(set);
    }

    /**
     * Применяет все зарегистрированные правила замены к каждой модели.
     */
    public List<CarModel> applyReplacements(List<CarModel> models) {
        return models.stream()
                .map(this::applyAllRules)
                .collect(Collectors.toList());
    }

    private CarModel applyAllRules(CarModel model) {
        CarModel result = model;
        for (ModelReplacementRule rule : rules) {
            result = rule.apply(result);
        }
        return result;
    }
}
