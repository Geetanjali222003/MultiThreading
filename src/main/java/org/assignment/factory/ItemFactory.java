package org.assignment.factory;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.model.Item;
import org.assignment.model.NikeItem;
import org.assignment.model.PumaItem;

public class ItemFactory {
    /**
     * Factory method to create an Item (PumaItem or NikeItem) based on brand.
     * For Nike, price must be non-null. For Puma, price should be null.
     */
    public static Item createItem(String id, Brand brand, String color, int size, ItemType type, Double price){
        if(brand == brand.PUMA){
            return new PumaItem(id,color,size,type);
        } else if (brand == Brand.NIKE) {
            if(price == null){
                throw new IllegalArgumentException("Price must be provided for Nike items.");
            }
            return new NikeItem(id,color,size,type,price);
        }else{
            throw new IllegalArgumentException("Unsupported brand: " + brand);
        }
    }
}
