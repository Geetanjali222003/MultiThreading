package org.assignment.service;

import org.assignment.enums.Brand;
import org.assignment.exception.FileProcessingException;
import org.assignment.model.Item;
import org.assignment.storage.InMemoryStore;
import org.assignment.util.CSVReaderUtil;

import java.io.File;
import java.util.List;

public class FileProcessorService {
    private final InMemoryStore store;

    public FileProcessorService(){
        this.store = InMemoryStore.getInstance();
    }

    /**
     * * Process a Puma CSV file and add items to store
     * @param file the Puma CSV file
     * @return number of items added
     */
    public int processPumaFile(File file){
        try{
            System.out.println("Processing Puma file: " + file.getName());
            List<Item> items = CSVReaderUtil.readPumaCSV(file);
            int addedCount = store.addItems(items);
            System.out.println("Added " + addedCount + " new Puma items from " + file.getName());
            return addedCount;
        }catch(FileProcessingException e){
            System.err.println("Error processing Puma file " + file.getName() + ": " + e.getMessage());
            return 0;
        }
    }

    /**
     * Process a Nike CSV file and add items to store
     * @param file the Nike CSV file
     * @return number of items added
     */
    public int processNikeFile(File file) {
        try {
            System.out.println("Processing Nike file: " + file.getName());
            List<Item> items = CSVReaderUtil.readNikeCSV(file);
            int addedCount = store.addItems(items);
            System.out.println("Added " + addedCount + " new Nike items from " + file.getName());
            return addedCount;
        } catch (FileProcessingException e) {
            System.err.println("Error processing Nike file " + file.getName() + ": " + e.getMessage());
            return 0;
        }
    }

    /**
     * Process a file based on its brand (determined by filename)
     * @param file the CSV file
     * @param brand the brand (PUMA or NIKE)
     * @return number of items added
     */
    public int processFile(File file, Brand brand) {
        if (brand == Brand.PUMA) {
            return processPumaFile(file);
        } else if (brand == Brand.NIKE) {
            return processNikeFile(file);
        } else {
            throw new IllegalArgumentException("Unsupported brand: " + brand);
        }
    }
}
