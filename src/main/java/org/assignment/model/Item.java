package org.assignment.model;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;

public interface Item {
    String getId();
    Brand getBrand();
    String getColor();
    int getSize();
    ItemType getType();
}
