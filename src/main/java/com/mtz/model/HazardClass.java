package com.mtz.controller;

public enum HazardClass {
    EXPLOSIVE("Клас 1: Вибухові речовини"),
    FLAMMABLE_LIQUID("Клас 3: Легкозаймисті рідини"),
    TOXIC("Клас 6: Токсичні речовини"),
    NONE("Не застосовується/Безпечно");

    private final String description;
    HazardClass(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
}