/**
 * Конкретная реализация стратегии замены:
 * если модель содержит ключевое слово — заменяет на указанное имя.
 *
 * Легко расширяется: для Nissan Leaf достаточно создать ещё один экземпляр,
 * не трогая существующий код (OCP).
 */
public class KeywordReplacementRule implements ModelReplacementRule {

    private final String keyword;
    private final String replacement;

    public KeywordReplacementRule(String keyword, String replacement) {
        this.keyword = keyword;
        this.replacement = replacement;
    }

    @Override
    public CarModel apply(CarModel model) {
        return model.containsKeyword(keyword)
                ? model.withName(replacement)
                : model;
    }
}
