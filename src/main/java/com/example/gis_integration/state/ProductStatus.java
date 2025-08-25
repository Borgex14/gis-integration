package com.example.gis_integration.state;

public enum ProductStatus {
    INTRODUCED("INTRODUCED", "Введен в оборот"),
    WITHDRAWN("WITHDRAWN", "Выведен из оборота"),
    IN_TRANSIT("IN_TRANSIT", "В пути"),
    RETURNED("RETURNED", "Возвращен"),
    DESTROYED("DESTROYED", "Уничтожен"),
    REMARKED("REMARKED", "Перемаркирован"),
    UNKNOWN("UNKNOWN", "Неизвестный статус");

    private final String code;
    private final String description;

    ProductStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ProductStatus fromCode(String code) {
        for (ProductStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return UNKNOWN;
    }
}