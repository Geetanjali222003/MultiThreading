package org.assignment.service;

import org.assignment.thread.ScheduledFileWatcher;

/**
 * Service layer wrapper for file watching functionality.
 * Delegates to ScheduledFileWatcher for actual thread management.
 */
//This class is a wrappper class facade design pattern
public class FileWatcherService {
    private final ScheduledFileWatcher scheduledWatcher;

    public FileWatcherService(String dataDirectory) {

        this.scheduledWatcher = new ScheduledFileWatcher(dataDirectory);
    }

    public void startWatching() {

        scheduledWatcher.startWatching();
    }

    public void stopWatching() {

        scheduledWatcher.stopWatching();
    }

    public int getProcessedFileCount() {

        return scheduledWatcher.getProcessedFileCount();
    }
}
