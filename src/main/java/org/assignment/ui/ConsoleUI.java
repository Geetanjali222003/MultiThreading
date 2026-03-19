package org.assignment.ui;

import org.assignment.enums.Brand;
import org.assignment.enums.FilterOption;
import org.assignment.exception.InvalidInputException;
import org.assignment.model.Item;
import org.assignment.service.FilterService;
import org.assignment.util.ValidationUtil;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final FilterService filterService;
    private final Scanner scanner;

    public ConsoleUI() {
        this.filterService = new FilterService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Start the interactive console UI
     */
    public void start() {
        System.out.println("\n========================================");
        System.out.println("Welcome to Item Search Application");
        System.out.println("========================================\n");

        while (true) {
            try {
                FilterOption option = displayMenuAndGetChoice();

                if (option == null) {
                    System.out.println("Exiting application. Goodbye!");
                    break;
                }

                processFilterOption(option);

            } catch (InvalidInputException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    /**
     * Display menu and get user's filter choice
     */
    private FilterOption displayMenuAndGetChoice() {
        System.out.println("\n--- Filter Options ---");
        System.out.println("1. COLOR");
        System.out.println("2. SIZE");
        System.out.println("3. COLOR AND SIZE");
        System.out.println("4. BRAND AND COLOR");
        System.out.println("5. BRAND AND SIZE");
        System.out.println("Type 'exit' to quit");
        System.out.print("\nChoose an option (1-5): ");

        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("exit")) {
            return null;
        }

        try {
            int choice = Integer.parseInt(input);
            return switch (choice) {
                case 1 -> FilterOption.COLOR;
                case 2 -> FilterOption.SIZE;
                case 3 -> FilterOption.COLOR_AND_SIZE;
                case 4 -> FilterOption.BRAND_AND_COLOR;
                case 5 -> FilterOption.BRAND_AND_SIZE;
                default -> throw new InvalidInputException("Invalid choice. Please enter 1-5 or 'exit'");
            };
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input. Please enter a number (1-5) or 'exit'");
        }
    }

    /**
     * Process the selected filter option
     */
    private void processFilterOption(FilterOption option) {
        List<Item> results = switch (option) {
            case COLOR -> filterByColor();
            case SIZE -> filterBySize();
            case COLOR_AND_SIZE -> filterByColorAndSize();
            case BRAND_AND_COLOR -> filterByBrandAndColor();
            case BRAND_AND_SIZE -> filterByBrandAndSize();
            default -> throw new InvalidInputException("Unsupported filter option");
        };

        ResultPrinter.print(results);
    }

    /**
     * Filter by color only
     */
    private List<Item> filterByColor() {
        String color = InputHelper.promptAndValidate(scanner,"Enter color: ", input -> {
            ValidationUtil.validateColor(input);
            return input;
        });
        return filterService.filterByColor(color);
    }


    /**
     * Filter by size only
     */
    private List<Item> filterBySize() {
        int size = InputHelper.promptAndValidate(scanner,"Enter size: ", ValidationUtil::validateSize);
        return filterService.filterBySize(size);
    }


    /**
     * Filter by color and size
     */
    private List<Item> filterByColorAndSize() {
        String color = InputHelper.promptAndValidate(scanner,"Enter color: ", input -> {
            ValidationUtil.validateColor(input);
            return input;
        });
        int size = InputHelper.promptAndValidate(scanner,"Enter size: ", ValidationUtil::validateSize);
        return filterService.filterByColorAndSize(color, size);
    }


    /**
     * Filter by brand and color
     */
    private List<Item> filterByBrandAndColor() {
        Brand brand = InputHelper.promptAndValidate(scanner,"Enter brand (PUMA/NIKE): ", ValidationUtil::validateBrand);
        String color = InputHelper.promptAndValidate(scanner,"Enter color: ", input -> {
            ValidationUtil.validateColor(input);
            return input;
        });
        return filterService.filterByBrandAndColor(brand, color);
    }


    /**
     * Filter by brand and size
     */
    private List<Item> filterByBrandAndSize() {
        Brand brand = InputHelper.promptAndValidate(scanner,"Enter brand (PUMA/NIKE): ", ValidationUtil::validateBrand);
        int size = InputHelper.promptAndValidate(scanner,"Enter size: ", ValidationUtil::validateSize);
        return filterService.filterByBrandAndSize(brand, size);
    }

    /**
     * Close scanner resource
     */
    public void close() {
        scanner.close();
    }
}
