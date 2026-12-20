package com.example.todo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Scanner;

/**
 * Command-line menu for the todo list app.
 */
public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        TodoManager manager = new TodoManager("todos.txt");
        Scanner sc = new Scanner(System.in);
        logger.info("Todo app started");

        int choice = 0;
        while (choice != 5) {
            System.out.println();
            System.out.println("===== Todo List =====");
            System.out.println("1. Add todo");
            System.out.println("2. List todos");
            System.out.println("3. Update todo");
            System.out.println("4. Delete todo");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            if (choice == 1) {
                addTodo(sc, manager);
            } else if (choice == 2) {
                listTodos(manager);
            } else if (choice == 3) {
                updateTodo(sc, manager);
            } else if (choice == 4) {
                deleteTodo(sc, manager);
            } else if (choice == 5) {
                System.out.println("Bye!");
            } else {
                logger.warn("Invalid menu choice entered");
                System.out.println("Invalid choice, try again.");
            }
        }

        logger.info("Todo app closed");
        sc.close();
    }

    private static void addTodo(Scanner sc, TodoManager manager) {
        System.out.print("Enter todo description: ");
        String text = sc.nextLine();
        if (text.isBlank()) {
            System.out.println("Description can't be empty!");
            return;
        }
        TodoItem item = manager.add(text);
        System.out.println("Added: " + item);
    }

    private static void listTodos(TodoManager manager) {
        List<TodoItem> items = manager.list();
        if (items.isEmpty()) {
            System.out.println("No todos yet.");
            return;
        }
        for (TodoItem item : items) {
            System.out.println(item);
        }
    }

    private static void updateTodo(Scanner sc, TodoManager manager) {
        int id = readId(sc);
        if (id == -1) {
            return;
        }
        TodoItem item = manager.find(id);
        if (item == null) {
            manager.update(id, null, false); // logs the warning
            System.out.println("Todo not found.");
            return;
        }
        System.out.println("Current: " + item);
        System.out.print("New description (press Enter to keep): ");
        String text = sc.nextLine();
        System.out.print("Mark as done? (y/n): ");
        boolean done = sc.nextLine().trim().equalsIgnoreCase("y");

        manager.update(id, text, done);
        System.out.println("Updated.");
    }

    private static void deleteTodo(Scanner sc, TodoManager manager) {
        int id = readId(sc);
        if (id == -1) {
            return;
        }
        if (manager.delete(id)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Todo not found.");
        }
    }

    // returns -1 if the user typed something that is not a number
    private static int readId(Scanner sc) {
        System.out.print("Enter todo id: ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            logger.warn("Invalid id entered");
            System.out.println("Please enter a number.");
            return -1;
        }
    }
}
