package org.assignment.util;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.model.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationUtilTest {

    // ==================== ID Validation Tests ====================

    @Test
    void testValidateId_ValidId_ShouldNotThrowException() {
        assertDoesNotThrow(() -> ValidationUtil.validateId("123"));
        assertDoesNotThrow(() -> ValidationUtil.validateId("ABC123"));
        assertDoesNotThrow(() -> ValidationUtil.validateId("  123  ")); // with spaces
    }


    // ==================== Brand Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"PUMA", "puma", "Puma", "NIKE", "nike", "Nike", "  PUMA  "})
    void testValidateBrand_ValidBrand_ShouldReturnBrand(String brand) {
        assertDoesNotThrow(() -> {
            Brand result = ValidationUtil.validateBrand(brand);
            assertNotNull(result);
            assertTrue(result == Brand.PUMA || result == Brand.NIKE);
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "ADIDAS", "REEBOK", "123", "PUMA123"})
    void testValidateBrand_InvalidBrand_ShouldThrowException(String brand) {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateBrand(brand));
    }

    @Test
    void testValidateBrand_ReturnsCorrectEnum() {
        assertEquals(Brand.PUMA, ValidationUtil.validateBrand("PUMA"));
        assertEquals(Brand.NIKE, ValidationUtil.validateBrand("nike"));
        assertEquals(Brand.PUMA, ValidationUtil.validateBrand("  puma  "));
    }

    // ==================== Color Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"red", "Blue", "GREEN", "Yellow", "black", "white"})
    void testValidateColor_ValidColor_ShouldNotThrowException(String color) {
        assertDoesNotThrow(() -> ValidationUtil.validateColor(color));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "red123", "blue!", "green@","color-red", "123", "red blue"})
    void testValidateColor_InvalidColor_ShouldThrowException(String color) {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateColor(color));
    }

    @Test
    void testValidateColor_WithNumbers_ShouldThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateColor("red123"));
        assertTrue(exception.getMessage().contains("must contain only alphabetic characters"));
    }

    @Test
    void testValidateColor_WithSpecialCharacters_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateColor("red-blue"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateColor("red!"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateColor("red@blue"));
    }


    // ==================== Size Validation Tests (int) ====================

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 10, 15, 20})
    void testValidateSize_ValidSize_ShouldNotThrowException(int size) {
        assertDoesNotThrow(() -> ValidationUtil.validateSize(size));
    }

    @ParameterizedTest
    @ValueSource(ints = {Constants.MIN_SIZE, 0, -1, -10, Constants.MAX_SIZE + 1, 100})
    void testValidateSize_InvalidSize_ShouldThrowException(int size) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateSize(size));
        assertTrue(exception.getMessage().contains("Size must be between"));
    }


    @Test
    void testValidateSize_BoundaryValues() {
        // Just above minimum
        assertDoesNotThrow(() -> ValidationUtil.validateSize(Constants.MIN_SIZE + 1));

        // At maximum
        assertDoesNotThrow(() -> ValidationUtil.validateSize(Constants.MAX_SIZE));

        // At minimum (should fail)
        assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateSize(Constants.MIN_SIZE));

        // Just above maximum (should fail)
        assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateSize(Constants.MAX_SIZE + 1));
    }

    // ==================== Size Validation Tests (String) ====================

    @ParameterizedTest
    @ValueSource(strings = {"5", "10", "15", "20", "  10  "})
    void testValidateSize_ValidSizeString_ShouldReturnInt(String sizeStr) {
        assertDoesNotThrow(() -> {
            int size = ValidationUtil.validateSize(sizeStr);
            assertTrue(size > Constants.MIN_SIZE && size <= Constants.MAX_SIZE);
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "abc", "12.5", "10a", "a10", "-5"})
    void testValidateSize_InvalidSizeString_ShouldThrowException(String sizeStr) {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateSize(sizeStr));
    }

    @Test
    void testValidateSize_NonNumericString_ShouldThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateSize("abc"));
        assertTrue(exception.getMessage().contains("must be a valid integer"));
    }


    // ==================== Type Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"SHOE", "shoe", "Shoe", "SHIRT", "shirt", "Shirt", "  SHOE  "})
    void testValidateType_ValidType_ShouldReturnItemType(String type) {
        assertDoesNotThrow(() -> {
            ItemType result = ValidationUtil.validateType(type);
            assertNotNull(result);
            assertTrue(result == ItemType.SHOE || result == ItemType.SHIRT);
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "PANTS", "JACKET", "123", "SHOE123"})
    void testValidateType_InvalidType_ShouldThrowException(String type) {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validateType(type));
    }


    @Test
    void testValidateType_ReturnsCorrectEnum() {
        assertEquals(ItemType.SHOE, ValidationUtil.validateType("SHOE"));
        assertEquals(ItemType.SHIRT, ValidationUtil.validateType("shirt"));
        assertEquals(ItemType.SHOE, ValidationUtil.validateType("  shoe  "));
    }

    // ==================== Price Validation Tests (double) ====================

    @ParameterizedTest
    @ValueSource(doubles = {0.0, 0.01, 100.50, 999.99, 10000})
    void testValidatePrice_ValidPrice_ShouldNotThrowException(double price) {
        assertDoesNotThrow(() -> ValidationUtil.validatePrice(price));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, -1, -100, -999.99})
    void testValidatePrice_NegativePrice_ShouldThrowException(double price) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validatePrice(price));
        assertTrue(exception.getMessage().contains("Price cannot be negative"));
    }


    // ==================== Price Validation Tests (String) ====================

    @ParameterizedTest
    @ValueSource(strings = {"0", "100", "999", "1000", "  500  "})
    void testValidatePrice_ValidPriceString_ShouldReturnDouble(String priceStr) {
        assertDoesNotThrow(() -> {
            double price = ValidationUtil.validatePrice(priceStr);
            assertTrue(price >= 0);
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "abc", "12.5.6", "100a", "a100", "-50"})
    void testValidatePrice_InvalidPriceString_ShouldThrowException(String priceStr) {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtil.validatePrice(priceStr));
    }


    @Test
    void testValidatePrice_NonNumericString_ShouldThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validatePrice("abc"));
        assertTrue(exception.getMessage().contains("must be a valid number"));
    }

    // ==================== CSV Row Length Validation Tests ====================

    @Test
    void testValidateCsvRowLength_ValidRow_ShouldNotThrowException() {
        String[] validRow = {"1", "PUMA", "red", "10", "SHOE"};
        assertDoesNotThrow(() -> ValidationUtil.validateCsvRowLength(validRow, 5, "PUMA"));
    }

    @Test
    void testValidateCsvRowLength_InvalidRowLength_ShouldThrowException() {
        String[] invalidRow = {"1", "PUMA", "red"};
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateCsvRowLength(invalidRow, 5, "PUMA"));
        assertTrue(exception.getMessage().contains("Invalid CSV format"));
        assertTrue(exception.getMessage().contains("Expected 5 columns"));
    }


    @Test
    void testValidateCsvRowLength_NullRow_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateCsvRowLength(null, 5, "PUMA"));
    }

    @Test
    void testValidateCsvRowLength_EmptyRow_ShouldThrowException() {
        String[] emptyRow = {};
        assertThrows(IllegalArgumentException.class,
                () -> ValidationUtil.validateCsvRowLength(emptyRow, 5, "PUMA"));
    }
}
