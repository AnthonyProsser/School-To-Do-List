import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Tasks task = new Tasks();

        task.printToDo();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.print("Enter command (add, remove, exit) --> ");
            String command = scanner.nextLine();
            switch (command) {
                case "add": {
                    String name = "";
                    do {
                        System.out.print("Enter task name --> ");
                        name = scanner.nextLine();
                        if (name.isBlank()) {
                            System.out.println("Task name cannot be empty.");
                        } else if (task.nameAlreadyExists(name)) {
                            System.out.println("Task name already exists. Please enter a different name.");
                        }
                    } while (task.nameAlreadyExists(name));
                    String dueDate = "";
                    do {
                        System.out.print("Enter due date (MM/DD) --> ");
                        dueDate = scanner.nextLine();
                        if (Tasks.formatDate(dueDate).equals("Invalid")) {
                            System.out.println("Invalid date. Please enter a valid date.");
                        }
                    } while (Tasks.formatDate(dueDate).equals("Invalid"));
                    task.addToDo(name, Tasks.formatDate(dueDate));
                    break;
                }
                case "remove": {
                    String name = "";
                    do {
                        System.out.print("Enter task name to remove --> ");
                        name = scanner.nextLine();
                        if (name.isBlank()){
                            System.out.println("No task removed.");
                            break;
                        }
                        if (!task.nameAlreadyExists(name)) {
                            System.out.println("Task name does not exist. Please enter a valid name.");
                        }
                    } while (!task.nameAlreadyExists(name));
                    task.removeToDo(name);
                    break;
                }
                case "exit", "": {
                    isRunning = false;
                    break;
                }
            }
            task.printToDo();
        }
        System.out.println("\nSaving tasks and exiting...");
        task.saveToDos();
        scanner.close();
    }

}