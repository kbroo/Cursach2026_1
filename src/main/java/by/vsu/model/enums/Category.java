package by.vsu.model.enums;

public enum Category {
    ELECTRONICS("Электроника"),
    ACCESSORIES("Аксессуары"),
    CLOTHING("Одежда"),
    BOOKS("Книги"),
    HOME("Бытовые");
    private final String displayName;

    Category(String displayName) {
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
