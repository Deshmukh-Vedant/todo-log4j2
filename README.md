# Todo List App (Java + Log4j 2)

A command-line todo list app. Todos are saved in a file, and every action is logged with Log4j 2.

## Features
- Add, list, update and delete todos
- Each todo has an id, a description and a status (done / not done)
- Todos are saved in `todos.txt`, so they are still there after restarting
- Log4j 2 logs every operation to `logs/todo.log`
- Warnings are logged for things like a todo id that does not exist

## How to Run
You need Java 17+ and Maven.

    mvn compile exec:java

## Menu

    1. Add todo
    2. List todos
    3. Update todo
    4. Delete todo
    5. Exit

## Logging
The Log4j 2 settings are in `src/main/resources/log4j2.xml`.
Log levels used: INFO for normal actions, WARN for invalid input or missing ids, ERROR for file problems.

## Author
Vedant Deshmukh
## Sample Log Output

    2026-12-20 13:49:38 [INFO] TodoManager - No data file found, starting with an empty list
    2026-12-20 13:49:38 [INFO] Main - Todo app started
    2026-12-20 13:50:56 [INFO] TodoManager - Added todo #1: Buy Milk
    2026-12-20 13:51:28 [INFO] TodoManager - Added todo #2: Finish Java Homework
    2026-12-20 13:51:39 [INFO] TodoManager - Listed 2 todo(s)
    2026-12-20 13:52:21 [INFO] TodoManager - Updated todo #1: Buy Milk and Bread (completed=true)
    2026-12-20 13:52:57 [INFO] TodoManager - Deleted todo #2
    2026-12-20 13:53:05 [INFO] Main - Todo app closed
    2026-12-20 13:54:15 [INFO] TodoManager - Loaded 1 todo(s) from todos.txt