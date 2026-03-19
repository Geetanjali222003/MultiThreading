
package org.assignment.util;

public class Constants {
    private Constants() {
        // Prevent instantiation
    }

    // File paths
    public static final String DATA_DIRECTORY = getDataDirectory();

    private static String getDataDirectory() {
        String dockerPath = "/app/data";
        String devPath = "src/main/resources/data";
        java.nio.file.Path path = java.nio.file.Paths.get(dockerPath);
        return java.nio.file.Files.exists(path) ? dockerPath : devPath;
    }

    // File patterns
    public static final String CSV_EXTENSION = ".csv";

    // Validation ranges
    public static final int MIN_SIZE = 3;
    public static final int MAX_SIZE = 20;

    // Scheduling
    public static final int FILE_SCAN_INTERVAL_SECONDS = 30;
    public static  final int THREAD_POOL_SIZE = 2; // One for Puma, one for Nike
}
