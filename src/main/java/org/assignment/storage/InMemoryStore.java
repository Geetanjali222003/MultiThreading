package org.assignment.storage;

import org.assignment.enums.Brand;
import org.assignment.model.Item;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStore {
    // Singleton instance
    private static volatile InMemoryStore instance = null;

    // Thread-safe map: compositeKey (brand_id) -> Item
    private final ConcurrentHashMap<String, Item> itemMap;

    private InMemoryStore(){

        itemMap = new ConcurrentHashMap<>();
    }

    // Double-checked locking for singleton instance
    public static InMemoryStore getInstance(){
        if(instance == null){
            synchronized (InMemoryStore.class){
                if(instance == null){
                    instance = new InMemoryStore();
                }
            }
        }
        return instance;
    }

    // Composite key generator
    private  String getKey(String id, Brand brand){

        return brand.name() + "_" + id;
    }

    // Add a single item (no duplicates)
    public boolean addItem(Item item){
        String key = getKey(item.getId(), item.getBrand());
        return itemMap.putIfAbsent(key, item) == null; // returns true if item was added, false if duplicate
    }

    // Add multiple items (no duplicates)
    public int addItems(Collection<?extends Item> items){
        int addedCount=0;
        for(Item item:items){
            if(addItem(item)){
                addedCount++;
            }
        }
        return addedCount;
    }

    // Get all items
    public List<Item> getAllItems(){
        return new ArrayList<>(itemMap.values());
    }

    //Get item count
    public int getItemCount(){

        return itemMap.size();
    }

    //Check if item exists
    public boolean containsItem(String id, Brand brand){
        String key = getKey(id, brand);
        return itemMap.containsKey(key);
    }

    //Clear all items(for testing purposes)
    public void clear(){

        itemMap.clear();
    }
}
