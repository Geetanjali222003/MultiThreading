package org.assignment.ui;

import java.util.Scanner;
import java.util.function.Function;

public class InputHelper {
    public static  <T> T promptAndValidate(Scanner scanner, String prompt, Function<String, T> validator) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return validator.apply(input);
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
                System.out.println();
            }
        }
    }

}
