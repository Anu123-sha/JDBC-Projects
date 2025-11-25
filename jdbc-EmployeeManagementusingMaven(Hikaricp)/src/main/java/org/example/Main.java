package org.example;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based launcher for the Employee CRUD app.
 * Uses safe input parsing (Scanner.nextLine + parse) to avoid InputMismatchException.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in).useDelimiter("\n");

    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("=== EMPLOYEE MANAGEMENT (JDBC + HikariCP) ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter Choice: ");

            switch (choice) {
                case 1:
                    addEmployeeFlow(dao);
                    break;
                case 2:
                    viewEmployeesFlow(dao);
                    break;
                case 3:
                    updateSalaryFlow(dao);
                    break;
                case 4:
                    deleteEmployeeFlow(dao);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }

        // close scanner when application exits
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== EMPLOYEE MENU ===");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Update Salary");
        System.out.println("4. Delete Employee");
        System.out.println("5. Exit");
    }

    private static void addEmployeeFlow(EmployeeDAO dao) {
        System.out.println("\n--- Add Employee ---");
        String name = readNonEmptyString("Name: ");
        double salary = readDouble("Salary: ");
        try {
            dao.addEmployee(new Employee(name, salary));
            System.out.println("Employee added successfully.");
        } catch (Exception e) {
            System.err.println("Failed to add employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void viewEmployeesFlow(EmployeeDAO dao) {
        System.out.println("\n--- Employees ---");
        try {
            List<Employee> list = dao.getAllEmployees();
            if (list.isEmpty()) {
                System.out.println("No employees found.");
                return;
            }
            System.out.printf("%-5s %-30s %-10s%n", "ID", "Name", "Salary");
            System.out.println("-----------------------------------------------------");
            for (Employee e : list) {
                System.out.printf("%-5d %-30s %-10.2f%n", e.getId(), e.getName(), e.getSalary());
            }
        } catch (Exception e) {
            System.err.println("Failed to fetch employees: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void updateSalaryFlow(EmployeeDAO dao) {
        System.out.println("\n--- Update Salary ---");
        int id = readInt("Employee ID: ");
        double newSalary = readDouble("New Salary: ");
        try {
            dao.updateEmployeeSalary(id, newSalary);
            System.out.println("Salary updated for employee id " + id);
        } catch (Exception e) {
            System.err.println("Failed to update salary: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void deleteEmployeeFlow(EmployeeDAO dao) {
        System.out.println("\n--- Delete Employee ---");
        int id = readInt("Employee ID: ");
        if (!confirm("Are you sure you want to delete employee id " + id + " (yes/no)? ")) {
            System.out.println("Delete cancelled.");
            return;
        }
        try {
            dao.deleteEmployee(id);
            System.out.println("Employee deleted (if existed) for id " + id);
        } catch (Exception e) {
            System.err.println("Failed to delete employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ------------------------------
    // Input helpers (safe parsing)
    // ------------------------------

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.next().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Input cannot be empty. Please enter a value.");
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.next().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.next().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please enter a valid number (e.g., 1, 2, 42).");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.next().trim().replaceAll(",", ""); // allow 10000 or 10,000
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please enter a numeric salary (e.g., 25000 or 25000.50).");
            }
        }
    }

    private static boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String ans = scanner.next().trim().toLowerCase();
            if (ans.equals("y") || ans.equals("yes")) return true;
            if (ans.equals("n") || ans.equals("no")) return false;
            System.out.println("Please answer 'yes' or 'no'.");
        }
    }
}
