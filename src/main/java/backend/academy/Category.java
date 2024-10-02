package backend.academy;

public enum Category implements SelectableEnum {
    ANIMALS,
    FOOD,
    MUSIC;

    @Override
    public  Category[] getValues() {
        return Category.values();
    }

    @Override
    public String value(String name) {
        return Category.valueOf(name.toUpperCase()).toString();
    }

    @Override
    public String getName() {
        return "Category";
    }
}
