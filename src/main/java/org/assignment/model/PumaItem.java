package org.assignment.model;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;

public class PumaItem implements Item {
    private final String id;
    private final Brand brand;
    private final String color;
    private final int size;
    private final ItemType type;

    public PumaItem(String id, String color, int size, ItemType type) {
        this.id = id;
        this.brand = Brand.PUMA;
        this.color = color;
        this.size = size;
        this.type = type;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public Brand getBrand() {
        return brand;
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public ItemType getType() {
        return type;
    }

    @Override
    public String toString() {
        return String.format("id = %s, brand = %s, color = %s, size = %d, type = %s",
                id, brand, color, size, type);
    }
}
