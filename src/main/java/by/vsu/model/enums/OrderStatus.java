package by.vsu.model.enums;

public enum OrderStatus {
    NEW("Оформлен"),
    PROCESS("В пути"),
    COMPLETED("Доставлен");

    private final String displayName;

    OrderStatus(String displayName) {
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
