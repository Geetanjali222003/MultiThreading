package org.assignment.ui;

import org.assignment.model.Item;
import org.assignment.model.NikeItem;

import java.util.List;

public class ResultPrinter {
    public static void print(List<Item> items) {
        System.out.println("\n--- Search Results ---");

        if (items.isEmpty()) {
            System.out.println("No items found matching your criteria.");
        } else {
            System.out.println("Found " + items.size() + " item(s):\n");
            int count = 1;
            for (Item item : items) {
                System.out.print("item" + count + " -> ");
                System.out.print("id = " + item.getId());
                System.out.print(", brand = " + item.getBrand());
                System.out.print(", color = " + item.getColor());
                System.out.print(", size = " + item.getSize());
                System.out.print(", type = " + item.getType());

                // If it's a Nike item, display price
                if (item instanceof NikeItem) {
                    NikeItem nikeItem = (NikeItem) item;
                    System.out.print(", price = " + nikeItem.getPrice());
                }

                System.out.println();
                count++;
            }
        }
    }
}
