package org.assignment.storage;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.model.Item;
import org.assignment.model.NikeItem;
import org.assignment.model.PumaItem;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryStoreTest {
    private InMemoryStore store;

    @BeforeEach
    void setUp() {
        store = InMemoryStore.getInstance();
        store.clear();
    }

    @AfterEach
    void tearDown() {
        store.clear();
    }

    // ==================== Singleton Tests ====================

    @Test
    void testGetInstance_ShouldReturnSameInstance() {
        InMemoryStore instance1 = InMemoryStore.getInstance();
        InMemoryStore instance2 = InMemoryStore.getInstance();
        assertSame(instance1, instance2);
    }

    // ==================== Add Single Item Tests ====================

    @Test
    void testAddItem_NewItem_ShouldReturnTrue() {
        Item item = new PumaItem("1", "red", 10, ItemType.SHOE);
        assertTrue(store.addItem(item));
        assertEquals(1, store.getItemCount());
    }

    @Test
    void testAddItem_DuplicateItem_ShouldReturnFalse() {
        Item item1 = new PumaItem("1", "red", 10, ItemType.SHOE);
        Item item2 = new PumaItem("1", "blue", 12, ItemType.SHIRT);

        assertTrue(store.addItem(item1));
        assertFalse(store.addItem(item2)); // Same ID and Brand
        assertEquals(1, store.getItemCount());
    }

    @Test
    void testAddItem_SameIdDifferentBrand_ShouldAddBoth() {
        Item pumaItem = new PumaItem("1", "red", 10, ItemType.SHOE);
        Item nikeItem = new NikeItem("1", "red", 10, ItemType.SHOE, 1000);

        assertTrue(store.addItem(pumaItem));
        assertTrue(store.addItem(nikeItem));
        assertEquals(2, store.getItemCount());
    }

    // ==================== Add Multiple Items Tests ====================

    @Test
    void testAddItems_WithDuplicates_ShouldSkipDuplicates() {

        Item item1 = new PumaItem("1", "red", 10, ItemType.SHOE);

        store.addItem(item1);

        List<Item> items = Arrays.asList(
                new PumaItem("1", "red", 10, ItemType.SHOE), // Duplicate
                new PumaItem("2", "blue", 12, ItemType.SHIRT)
        );

        int added = store.addItems(items);
        assertEquals(1, added); // Only one new item added
        assertEquals(2, store.getItemCount());
    }

    @Test
    void testAddItems_MultipleNewItems_ShouldAddAll() {
        List<Item> items = Arrays.asList(
                new PumaItem("1", "red", 10, ItemType.SHOE),
                new PumaItem("2", "blue", 12, ItemType.SHIRT),
                new NikeItem("1", "red", 10, ItemType.SHOE, 1000)
        );

        int added = store.addItems(items);
        assertEquals(3, added);
        assertEquals(3, store.getItemCount());
    }

    @Test
    void testAddItems_EmptyList_ShouldReturnZero() {
        int added = store.addItems(List.of());
        assertEquals(0, added);
        assertEquals(0, store.getItemCount());
    }

    @Test
    void testAddItem_MultipleItemsWithDifferentAttributes_ShouldAddAll() {
        // Different colors
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));
        store.addItem(new PumaItem("2", "blue", 10, ItemType.SHOE));

        // Different sizes
        store.addItem(new PumaItem("3", "red", 12, ItemType.SHOE));

        // Different types
        store.addItem(new PumaItem("4", "red", 10, ItemType.SHIRT));

        assertEquals(4, store.getItemCount());
    }

    // ==================== Get All Items Tests ====================

    @Test
    void testGetAllItems_EmptyStore_ShouldReturnEmptyList() {
        List<Item> items = store.getAllItems();
        assertNotNull(items);
        assertTrue(items.isEmpty());
    }

    @Test
    void testGetAllItems_WithItems_ShouldReturnAllItems() {
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));
        store.addItem(new NikeItem("2", "blue", 12, ItemType.SHIRT, 1500));

        List<Item> items = store.getAllItems();
        assertEquals(2, items.size());
    }


    // ==================== Contains Item Tests ====================

    @Test
    void testContainsItem_ExistingItem_ShouldReturnTrue() {
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));
        assertTrue(store.containsItem("1", Brand.PUMA));
    }

    @Test
    void testContainsItem_NonExistingItem_ShouldReturnFalse() {
        assertFalse(store.containsItem("999", Brand.PUMA));
    }

    @Test
    void testContainsItem_SameIdDifferentBrand_ShouldReturnFalseForNonExisting() {
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));
        assertFalse(store.containsItem("1", Brand.NIKE));
    }

    // ==================== Thread Safety Tests ====================

    @Test
    void testConcurrentAccess_MultipleThreads_ShouldHandleCorrectly() throws InterruptedException {
        int threadCount =10;
        Thread[] threads = new Thread[threadCount];

        for(int i=0;i<threadCount;i++){
            final int id =i;
            threads[i] = new Thread(() -> {
                store.addItem(new PumaItem(String.valueOf(id), "red", 10, ItemType.SHOE));
            });
        }

        for(Thread thread : threads){
            thread.start();
        }

        for(Thread thread : threads){
            thread.join();
        }

        assertEquals(threadCount,store.getItemCount());
    }

}
