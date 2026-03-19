package org.assignment.service;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.model.Item;
import org.assignment.model.NikeItem;
import org.assignment.model.PumaItem;
import org.assignment.storage.InMemoryStore;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FilterServiceTest {
    private FilterService filterService;
    private InMemoryStore store;

    @BeforeEach
    void setUp() {
        store = InMemoryStore.getInstance();
        store.clear();
        filterService = new FilterService();

        // Add test data
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));
        store.addItem(new PumaItem("2", "blue", 10, ItemType.SHOE));
        store.addItem(new PumaItem("3", "red", 12, ItemType.SHIRT));
        store.addItem(new NikeItem("4", "red", 10, ItemType.SHOE, 1000));
        store.addItem(new NikeItem("5", "blue", 12, ItemType.SHIRT, 1500));
        store.addItem(new NikeItem("6", "green", 10, ItemType.SHOE, 2000));
    }

    @AfterEach
    void tearDown() {
        store.clear();
    }

    // ==================== Filter By Color Tests ====================

    @Test
    void testFilterByColor_ExistingColor_ShouldReturnMatchingItems() {
        List<Item> result = filterService.filterByColor("red");
        assertEquals(3, result.size());
        assertTrue(result.stream().allMatch(item -> item.getColor().equalsIgnoreCase("red")));
    }

    @Test
    void testFilterByColor_NonExistingColor_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterByColor("yellow");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterByColor_CaseInsensitive_ShouldReturnMatchingItems() {
        List<Item> result1 = filterService.filterByColor("RED");
        List<Item> result2 = filterService.filterByColor("red");
        List<Item> result3 = filterService.filterByColor("Red");

        assertEquals(result1.size(), result2.size());
        assertEquals(result2.size(), result3.size());
    }

    // ==================== Filter By Size Tests ====================

    @Test
    void testFilterBySize_ExistingSize_ShouldReturnMatchingItems() {
        List<Item> result = filterService.filterBySize(10);
        assertEquals(4, result.size());
        assertTrue(result.stream().allMatch(item -> item.getSize() == 10));
    }

    @Test
    void testFilterBySize_NonExistingSize_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterBySize(99);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterBySize_MultipleMatchingItems_ShouldReturnAll() {
        List<Item> result = filterService.filterBySize(12);
        assertEquals(2, result.size());
    }

    // ==================== Filter By Color And Size Tests ====================

    @Test
    void testFilterByColorAndSize_ExistingCombination_ShouldReturnMatchingItems() {
        List<Item> result = filterService.filterByColorAndSize("red", 10);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(item ->
                item.getColor().equalsIgnoreCase("red") && item.getSize() == 10));
    }

    @Test
    void testFilterByColorAndSize_NonExistingCombination_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterByColorAndSize("yellow", 10);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterByColorAndSize_ColorExistsSizeDoesNot_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterByColorAndSize("red", 99);
        assertTrue(result.isEmpty());
    }


    // ==================== Filter By Brand And Color Tests ====================

    @Test
    void testFilterByBrandAndColor_ExistingCombination_ShouldReturnMatchingItems() {
        List<Item> result = filterService.filterByBrandAndColor(Brand.PUMA, "red");
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(item ->
                item.getBrand() == Brand.PUMA && item.getColor().equalsIgnoreCase("red")));
    }

    @Test
    void testFilterByBrandAndColor_NonExistingCombination_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterByBrandAndColor(Brand.PUMA, "green");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterByBrandAndColor_DifferentBrand_ShouldReturnOnlyMatchingBrand() {
        List<Item> pumaRed = filterService.filterByBrandAndColor(Brand.PUMA, "red");
        List<Item> nikeRed = filterService.filterByBrandAndColor(Brand.NIKE, "red");

        assertEquals(2, pumaRed.size());
        assertEquals(1, nikeRed.size());
    }


    // ==================== Filter By Brand And Size Tests ====================

    @Test
    void testFilterByBrandAndSize_ExistingCombination_ShouldReturnMatchingItems() {
        List<Item> result = filterService.filterByBrandAndSize(Brand.PUMA, 10);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(item ->
                item.getBrand() == Brand.PUMA && item.getSize() == 10));
    }

    @Test
    void testFilterByBrandAndSize_NonExistingCombination_ShouldReturnEmptyList() {
        List<Item> result = filterService.filterByBrandAndSize(Brand.PUMA, 99);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterByBrandAndSize_DifferentBrand_ShouldReturnOnlyMatchingBrand() {
        List<Item> puma10 = filterService.filterByBrandAndSize(Brand.PUMA, 10);
        List<Item> nike10 = filterService.filterByBrandAndSize(Brand.NIKE, 10);

        assertEquals(2, puma10.size());
        assertEquals(2, nike10.size());
    }


    // ==================== Edge Cases ====================

    @Test
    void testFilter_WithOnlyOneItem_ShouldWorkCorrectly() {
        store.clear();
        store.addItem(new PumaItem("1", "red", 10, ItemType.SHOE));

        List<Item> result = filterService.filterByColor("red");
        assertEquals(1, result.size());
    }

    @Test
    void testFilter_EmptyStore_ShouldReturnEmptyList() {
        store.clear();

        assertTrue(filterService.filterByColor("red").isEmpty());
        assertTrue(filterService.filterBySize(10).isEmpty());
        assertTrue(filterService.filterByColorAndSize("red", 10).isEmpty());
        assertTrue(filterService.filterByBrandAndColor(Brand.PUMA, "red").isEmpty());
        assertTrue(filterService.filterByBrandAndSize(Brand.PUMA, 10).isEmpty());
    }

    @Test
    void testFilter_MultipleBrandsAndColors_ShouldFilterCorrectly() {
        // Add more diverse data
        store.addItem(new PumaItem("7", "yellow", 8, ItemType.SHIRT));
        store.addItem(new NikeItem("8", "yellow", 8, ItemType.SHIRT, 3000));

        List<Item> yellowItems = filterService.filterByColor("yellow");
        assertEquals(2, yellowItems.size());

        List<Item> pumaYellow = filterService.filterByBrandAndColor(Brand.PUMA, "yellow");
        assertEquals(1, pumaYellow.size());
    }

}
