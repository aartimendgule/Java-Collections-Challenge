
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // ArrayList demonstration
    static void arrayListOperations() {

        ArrayList<String> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== ARRAYLIST OPERATIONS =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display Students");
            System.out.println("6. Back to Main Menu");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    students.add(scanner.nextLine());
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter student name to remove: ");
                    String removeName = scanner.nextLine();

                    if (students.remove(removeName)) {
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to update: ");
                    String oldName = scanner.nextLine();

                    int index = students.indexOf(oldName);

                    if (index != -1) {
                        System.out.print("Enter new student name: ");
                        String newName = scanner.nextLine();
                        students.set(index, newName);
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter student name to search: ");
                    String searchName = scanner.nextLine();

                    if (students.contains(searchName)) {
                        System.out.println("Student found!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.println("Student List: " + students);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // HashMap demonstration
    static void hashMapOperations() {

        HashMap<Integer, String> employees = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== HASHMAP OPERATIONS =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Retrieve Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Check Employee ID");
            System.out.println("5. Display Employees");
            System.out.println("6. Back to Main Menu");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    int id = readInteger("Enter Employee ID: ");
                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID already exists!");
                    } else if (name.trim().isEmpty()) {
                        System.out.println("Employee name cannot be empty!");
                    } else {
                        employees.put(id, name);
                        System.out.println("Employee inserted successfully!");
                    }
                    break;

                case 2:
                    id = readInteger("Enter Employee ID: ");

                    if (employees.containsKey(id)) {
                        System.out.println("Employee Name: " + employees.get(id));
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 3:
                    id = readInteger("Enter Employee ID to update: ");

                    if (employees.containsKey(id)) {
                        System.out.print("Enter new Employee Name: ");
                        name = scanner.nextLine();

                        if (name.trim().isEmpty()) {
                            System.out.println("Employee name cannot be empty!");
                        } else {
                            employees.put(id, name);
                            System.out.println("Employee updated successfully!");
                        }
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    id = readInteger("Enter Employee ID: ");

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID exists!");
                    } else {
                        System.out.println("Employee ID does not exist!");
                    }
                    break;

                case 5:
                    System.out.println("Employee Records:");

                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        for (Integer key : employees.keySet()) {
                            System.out.println(key + " : " + employees.get(key));
                        }
                    }
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // Queue demonstration
    static void queueOperations() {

        Queue<String> tasks = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== QUEUE OPERATIONS =====");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Next Task");
            System.out.println("4. Display All Tasks");
            System.out.println("5. Back to Main Menu");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    System.out.print("Enter Task Name: ");
                    String task = scanner.nextLine();

                    if (task.trim().isEmpty()) {
                        System.out.println("Task name cannot be empty!");
                    } else {
                        tasks.add(task);
                        System.out.println("Task added successfully!");
                    }
                    break;

                case 2:
                    if (!tasks.isEmpty()) {
                        System.out.println("Removed Task: " + tasks.remove());
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 3:
                    if (!tasks.isEmpty()) {
                        System.out.println("Next Task: " + tasks.peek());
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 4:
                    System.out.println("Task Queue: " + tasks);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // Handles invalid numeric input
    static int readInteger(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Main menu
    public static void main(String[] args) {

        int choice;

        System.out.println("\nWELCOME TO JAVA COLLECTIONS CHALLENGE");

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. ArrayList Operations");
            System.out.println("2. HashMap Operations");
            System.out.println("3. Queue Operations");
            System.out.println("4. Exit");
            System.out.println("===============================");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    arrayListOperations();
                    break;

                case 2:
                    hashMapOperations();
                    break;

                case 3:
                    queueOperations();
                    break;

                case 4:
                    System.out.println("Thank you for using Java Collections Challenge!");
                    break;

                default:
                    System.out.println("Invalid choice! Select between 1 and 4.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
