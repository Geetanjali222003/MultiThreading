package org.assignment.ui;

import org.assignment.exception.InvalidInputException;

import java.util.Scanner;
import java.util.function.Function;

public class InputHelper {
    public static  <T> T promptAndValidate(Scanner scanner, String prompt, Function<String, T> validator) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return validator.apply(input);
            } catch (InvalidInputException e) {
                System.err.println("Error: " + e.getMessage());
                System.out.println();
            }
        }
    }

}
