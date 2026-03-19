package org.assignment.service;

import org.assignment.enums.Brand;
import org.assignment.model.Item;
import org.assignment.storage.InMemoryStore;

import java.util.List;
import java.util.stream.Collectors;

public class FilterService {
    private final InMemoryStore store;

    public FilterService(){

        this.store = InMemoryStore.getInstance();
    }

    /**
     * Filter items by color only
     */
    public List<Item> filterByColor(String color){
        return store.getAllItems().stream()
                .filter(item->item.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }

    /**
     * Filter items by size only
     */
    public List<Item> filterBySize(int size){
        return store.getAllItems().stream()
                .filter(item->item.getSize()==size)
                .collect(Collectors.toList());
    }

    /**
     * Filter items by both color and size
     */
    public List<Item> filterByColorAndSize(String color, int size) {
        return store.getAllItems().stream()
                .filter(item -> item.getColor().equalsIgnoreCase(color) && item.getSize() == size)
                .collect(Collectors.toList());
    }

    /**
     * Filter items by brand and color
     */
    public List<Item> filterByBrandAndColor(Brand brand, String color) {
        return store.getAllItems().stream()
                .filter(item -> item.getBrand() == brand && item.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }

    /**
     * Filter items by brand and size
     */
    public List<Item> filterByBrandAndSize(Brand brand, int size) {
        return store.getAllItems().stream()
                .filter(item -> item.getBrand() == brand && item.getSize() == size)
                .collect(Collectors.toList());
    }

    /**
     * Get all items (no filter)
     */
    public List<Item> getAllItems() {
        return store.getAllItems();
    }
}
