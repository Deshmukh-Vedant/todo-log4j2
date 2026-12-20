package com.example.todo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles add, list, update and delete, and keeps the todos saved in a file.
 */
public class TodoManager {

    private static final Logger logger = LogManager.getLogger(TodoManager.class);

    private final File file;
    private final List<TodoItem> items = new ArrayList<>();
    private int nextId = 1;

    public TodoManager(String fileName) {
        this.file = new File(fileName);
        load();
    }

    // read the saved todos when the app starts
    private void load() {
        if (!file.exists()) {
            logger.info("No data file found, starting with an empty list");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                TodoItem item = TodoItem.fromFileLine(line);
                if (item == null) {
                    logger.warn("Skipping invalid line in data file: {}", line);
                    continue;
                }
                items.add(item);
                if (item.getId() >= nextId) {
                    nextId = item.getId() + 1;
                }
            }
            logger.info("Loaded {} todo(s) from {}", items.size(), file.getName());
        } catch (IOException e) {
            logger.error("Could not read {}", file.getName(), e);
        }
    }

    // write the whole list back to the file after every change
    private void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (TodoItem item : items) {
                bw.write(item.toFileLine());
                bw.newLine();
            }
        } catch (IOException e) {
            logger.error("Could not save todos to {}", file.getName(), e);
        }
    }

    // tabs and new lines would break the file format
    private String clean(String text) {
        return text.replace("\t", " ").replace("\n", " ").trim();
    }

    public TodoItem add(String description) {
        TodoItem item = new TodoItem(nextId++, clean(description), false);
        items.add(item);
        save();
        logger.info("Added todo #{}: {}", item.getId(), item.getDescription());
        return item;
    }

    public List<TodoItem> list() {
        logger.info("Listed {} todo(s)", items.size());
        return new ArrayList<>(items);
    }

    public TodoItem find(int id) {
        for (TodoItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean update(int id, String newDescription, boolean completed) {
        TodoItem item = find(id);
        if (item == null) {
            logger.warn("Update failed, todo #{} not found", id);
            return false;
        }
        if (newDescription != null && !newDescription.isBlank()) {
            item.setDescription(clean(newDescription));
        }
        item.setCompleted(completed);
        save();
        logger.info("Updated todo #{}: {} (completed={})", id, item.getDescription(), completed);
        return true;
    }

    public boolean delete(int id) {
        TodoItem item = find(id);
        if (item == null) {
            logger.warn("Delete failed, todo #{} not found", id);
            return false;
        }
        items.remove(item);
        save();
        logger.info("Deleted todo #{}", id);
        return true;
    }
}
