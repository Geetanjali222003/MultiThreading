package org.assignment.thread;

import org.assignment.enums.Brand;
import org.assignment.util.Constants;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledFileWatcher {
    private final ScheduledExecutorService scheduler;
    private final Set<String> processedFiles;
    private final String dataDirectory;

    private static final int SCAN_INTERVAL_SECONDS = Constants.FILE_SCAN_INTERVAL_SECONDS;
    private static final int THREAD_POOL_SIZE = Constants.THREAD_POOL_SIZE;

    public ScheduledFileWatcher(String dataDirectory) {
        this.dataDirectory = dataDirectory;
        this.scheduler = Executors.newScheduledThreadPool(THREAD_POOL_SIZE);
        // Use ConcurrentHashMap.newKeySet() for thread-safe set
        this.processedFiles = ConcurrentHashMap.newKeySet();
    }


    /**
     * Start both Puma and Nike file watcher threads
     */
    public void startWatching() {
        System.out.println("========================================");
        System.out.println("Starting File Watcher Threads");
        System.out.println("========================================");
        System.out.println("Monitoring directory: " + dataDirectory);
        System.out.println("Scan interval: " + SCAN_INTERVAL_SECONDS + " seconds");
        System.out.println();

        // Create and schedule Puma file watcher
        FileWatcherThread pumaWatcher = new FileWatcherThread(Brand.PUMA, dataDirectory, processedFiles);
        scheduler.scheduleAtFixedRate(
                pumaWatcher,
                0,
                SCAN_INTERVAL_SECONDS,
                TimeUnit.SECONDS
        );
        System.out.println("✓ PUMA watcher thread started");

        FileWatcherThread nikeWatcher = new FileWatcherThread(Brand.NIKE, dataDirectory, processedFiles);
        scheduler.scheduleAtFixedRate(
                nikeWatcher,
                0,
                SCAN_INTERVAL_SECONDS,
                TimeUnit.SECONDS
        );
        System.out.println("✓ NIKE watcher thread started");
        System.out.println();
    }

    /**
     * Stop all watcher threads gracefully
     */
    public void stopWatching(){
        System.out.println("\n========================================");
        System.out.println("Stopping File Watcher Threads");
        System.out.println("========================================");

        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("Force stopping threads...");
                scheduler.shutdownNow();
            }
            System.out.println("✓ All watcher threads stopped");
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("Thread shutdown interrupted");
        }
    }

    /**
     * Get count of processed files
     */
    public int getProcessedFileCount() {

        return processedFiles.size();
    }

    /**
     * Get set of processed files
     */
    public Set<String> getProcessedFiles() {

        return new HashSet<>(processedFiles);
    }

}
