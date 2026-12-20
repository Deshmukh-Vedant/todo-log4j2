package com.example.todo;

/**
 * One todo entry with an id, a description and a done/not done status.
 */
public class TodoItem {

    private final int id;
    private String description;
    private boolean completed;

    public TodoItem(int id, String description, boolean completed) {
        this.id = id;
        this.description = description;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /** Line format used in the data file: id TAB status TAB description */
    public String toFileLine() {
        return id + "\t" + completed + "\t" + description;
    }

    /** Builds an item from a file line, or returns null if the line is invalid. */
    public static TodoItem fromFileLine(String line) {
        String[] parts = line.split("\t", 3);
        if (parts.length < 3) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            boolean done = Boolean.parseBoolean(parts[1].trim());
            return new TodoItem(id, parts[2], done);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return id + ". [" + (completed ? "x" : " ") + "] " + description;
    }
}
