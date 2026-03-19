package org.assignment;

import org.assignment.service.FileWatcherService;
import org.assignment.ui.ConsoleUI;
import org.assignment.util.Constants;

public class Application {
    private static final String DATA_DIRECTORY = Constants.DATA_DIRECTORY;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Core Java Assignment Application");
        System.out.println("========================================\n");

        // Start file watcher service (with 2 threads: Puma and Nike)
        FileWatcherService fileWatcher = new FileWatcherService(DATA_DIRECTORY);
        fileWatcher.startWatching();

        // Give threads time to process initial files
        System.out.println("Loading initial data...");
        try {
            Thread.sleep(3000); // Wait 3 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Initial data loaded. Total files processed: "
                + fileWatcher.getProcessedFileCount());

        // Start console UI for user interaction
        ConsoleUI consoleUI = new ConsoleUI();
        consoleUI.start();

        // Cleanup on exit
        consoleUI.close();
        fileWatcher.stopWatching();

        System.out.println("\n========================================");
        System.out.println("Application terminated successfully");
        System.out.println("========================================");
    }
}
