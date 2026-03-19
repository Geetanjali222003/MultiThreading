package org.assignment.util;

import org.assignment.enums.Brand;
import org.assignment.enums.ItemType;
import org.assignment.exception.FileProcessingException;
import org.assignment.exception.InvalidInputException;
import org.assignment.factory.ItemFactory;
import org.assignment.model.Item;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {
    private static final int PUMA_COLUMN_COUNT = 5;
    private static final int NIKE_COLUMN_COUNT = 6;

    private CSVReaderUtil(){
        // Private constructor to prevent instantiation
    }

    // Checks if a line is a header line (contains column names)
    private  static boolean isHeaderLine(String line){
        String upperLine = line.toUpperCase();
        return upperLine.contains("ID") && upperLine.contains("BRAND") && upperLine.contains("COLOR");
    }


    /*
     * Parses a single line from Puma CSV
     * Format: ID, Brand, Color, Size, Type
     */
    private static Item parsePumaLine(String line){
        String[] columns = line.split(",");
        ValidationUtil.validateCsvRowLength(columns, PUMA_COLUMN_COUNT, "PUMA");

        String id = columns[0].trim();
        String brand = columns[1].trim();
        String color = columns[2].trim();
        String sizeStr = columns[3].trim();
        String type = columns[4].trim();

        // validate all fields
        ValidationUtil.validateId(id);
        Brand validatedBrand = ValidationUtil.validateBrand(brand);
        ValidationUtil.validateColor(color);
        int validatedSize = ValidationUtil.validateSize(sizeStr);
        ItemType itemType = ValidationUtil.validateType(type);

        return ItemFactory.createItem(id, validatedBrand, color, validatedSize, itemType, null);
     }


    /*
     * Reads a Puma CSV file and returns a list of Item objects
     * CSV Format: ID, Brand, Color, Size, Type
     *
     * @param file the CSV file to read
     * @return list of PumaItem objects
     * @throws FileProcessingException if file cannot be read
     */
    public static List<Item> readPumaCSV(File file){
        List<Item> items = new ArrayList<>();
        int lineNumber = 0;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            boolean isFirstLine = true;

            while((line = reader.readLine())!=null) {
                lineNumber++;

                // Skip header line if present
                if (isFirstLine && isHeaderLine(line)) {
                    isFirstLine = false;
                    continue;
                }
                isFirstLine = false;

                //Skip empty lines
                if (line.trim().isEmpty())
                    continue;

                try {
                    Item item = parsePumaLine(line);
                    items.add(item);
                } catch (InvalidInputException e) {
                    System.err.println("Warning: Skipping invalid line " + lineNumber + " in file "
                            + file.getName() + ": " + e.getMessage());
                }
            }
        }catch (IOException e){
            throw new FileProcessingException("Failed to read Puma CSV file: " + file.getName(), e);
        }

        return items;
    }


        /*
        * Parses a single line from Nike CSV
        * Format: ID, Brand, Color, Size, Type, Price
        */
    private static Item parseNikeLine(String line){
        String[] columns = line.split(",");
        ValidationUtil.validateCsvRowLength(columns, NIKE_COLUMN_COUNT, "NIKE");

        String id = columns[0].trim();
        String brand = columns[1].trim();
        String color = columns[2].trim();
        String sizeStr = columns[3].trim();
        String type = columns[4].trim();
        String priceStr = columns[5].trim();

        // validate all fields
        ValidationUtil.validateId(id);
        Brand validatedBrand = ValidationUtil.validateBrand(brand);
        ValidationUtil.validateColor(color);
        int validatedSize = ValidationUtil.validateSize(sizeStr);
        ItemType itemType = ValidationUtil.validateType(type);
        double price = ValidationUtil.validatePrice(priceStr);

        // Use factory to create item
        return ItemFactory.createItem(id, validatedBrand, color, validatedSize, itemType, price);
    }


    /*
     * Reads a Nike CSV file and returns a list of Item objects
     * CSV Format: ID, Brand, Color, Size, Type, Price
     *
     * @param file the CSV file to read
     * @return list of NikeItem objects
     * @throws FileProcessingException if file cannot be read
     */
    public static List<Item> readNikeCSV(File file){
        List<Item> items = new ArrayList<>();
        int lineNumber = 0;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            boolean isFirstLine = true;

            while((line = reader.readLine())!=null){
                lineNumber++;

                // Skip header line if present
                if(isFirstLine && isHeaderLine(line)){
                    isFirstLine=false;
                    continue;
                }
                isFirstLine=false;

                // Skip empty lines
                if(line.trim().isEmpty())
                    continue;

                try{
                    Item item = parseNikeLine(line);
                    items.add(item);
                }catch(InvalidInputException e) {
                    System.err.println("Warning: Skipping invalid line " + lineNumber + " in file "
                            + file.getName() + ": " + e.getMessage());
                }
            }
        }catch(IOException e){
            throw new FileProcessingException("Failed to read Nike CSV file: " + file.getName(), e);
        }
        return items;
    }
}
