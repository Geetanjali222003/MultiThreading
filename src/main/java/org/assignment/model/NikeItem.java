package org.assignment.model;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;

public class NikeItem implements  Item{
    private final String id;
    private final Brand brand;
    private  final String color;
    private final int size;
    private  final ItemType type;
    private final double price;

    public NikeItem(String id, String color,int size, ItemType type, double price) {
        this.id = id;
        this.brand = Brand.NIKE;
        this.color = color;
        this.size = size;
        this.type = type;
        this.price = price;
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

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("id = %s, brand = %s, color = %s, size = %d, type = %s, price = %.2f",
                id, brand, color, size, type, price);
    }
}
