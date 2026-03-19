package org.assignment.util;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.exception.InvalidInputException;

public class ValidationUtil {
    private ValidationUtil(){
        // Private constructor to prevent instantiation
    }

    public static void validateId(String id){
        if(id==null || id.trim().isEmpty()) {
            throw new InvalidInputException("ID cannot be null or empty");
        }
    }

    public static Brand validateBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidInputException("Brand cannot be null or empty");
        }
        try {
            return Brand.valueOf(brand.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid brand: " + brand + ". Must bew PUMA or NIKE");
        }
    }

    public static void validateColor(String color) {
        if (color == null || color.trim().isEmpty() ) {
            throw new InvalidInputException("Color cannot be null or empty");
        }
        if (!color.matches("^[a-zA-Z]+$")) {
            throw new InvalidInputException("Color must contain only alphabetic characters (no numbers or special characters): " + color);
        }
    }

    public static  void validateSize(int size){
        if(size<= Constants.MIN_SIZE || size > Constants.MAX_SIZE) {
            throw new InvalidInputException(String.format("Size must be between %d and %d. Provided: %d",
                    Constants.MIN_SIZE , Constants.MAX_SIZE, size));
        }
    }

    public static int validateSize(String sizeStr){
        if(sizeStr == null || sizeStr.trim().isEmpty()) {
            throw new InvalidInputException("Size cannot be null or empty");
        }
        try {
            int size = Integer.parseInt(sizeStr.trim());
            validateSize(size);
            return size;
        }catch(NumberFormatException e) {
            throw new InvalidInputException("Size must be a valid integer: " + sizeStr);
        }
    }

    public static ItemType validateType(String type){
        if (type == null || type.trim().isEmpty()) {
            throw new InvalidInputException("Type cannot be null or empty");
        }
        try {
            return ItemType.valueOf(type.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid type: " + type + ". Must be SHOE or SHIRT");
        }
    }


    public static void validatePrice(double price) {
        if (price < 0) {
            throw new InvalidInputException("Price cannot be negative. Provided: " + price);
        }
    }

    public static double validatePrice(String priceStr){
        if(priceStr==null || priceStr.trim().isEmpty()) {
            throw new InvalidInputException("Price cannot be null or empty");
        }

        try{
            int price =Integer.parseInt(priceStr.trim());
            validatePrice(price);
            return price;
        }catch (NumberFormatException e) {
            throw new InvalidInputException("Price must be a valid number. Provided: " + priceStr);
        }
    }


    /**
     * Validates a CSV row has the expected number of columns
     * @param row the CSV row array
     * @param expectedColumns the expected number of columns
     * @param brand the brand for error message
     * @throws InvalidInputException if column count doesn't match
     */
    public static void validateCsvRowLength(String[] row, int expectedColumns, String brand) {
        if (row == null || row.length != expectedColumns) {
            throw new InvalidInputException(
                    String.format("Invalid CSV format for %s. Expected %d columns, found %d",
                            brand, expectedColumns, row == null ? 0 : row.length)
            );
        }
    }

}
