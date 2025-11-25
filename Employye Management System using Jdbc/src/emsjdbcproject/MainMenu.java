package emsjdbcproject;

import java.util.Scanner;

import emsjdbcproject.Employee;
import emsjdbcproject.EmployeeDAO;
import emsjdbcproject.EmployeeDAOImpl;
import emsjdbcproject.AuthService;


public class MainMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();

        System.out.println("=== EMPLOYEE MANAGEMENT SYSTEM ===");
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        if (!auth.login(u, p)) {
            System.out.println("Login Failed!");
            return;
        }

        EmployeeDAO dao = new EmployeeDAOImpl();

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Salary: ");
                    double sal = sc.nextDouble();
                    dao.addEmployee(new Employee(id, name, email, sal));
                    break;

                case 2:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String n = sc.nextLine();
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Salary: ");
                    double s = sc.nextDouble();
                    dao.updateEmployee(new Employee(uid, n, e, s));
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.deleteEmployee(sc.nextInt());
                    break;

                case 4:
                    dao.getAllEmployees().forEach(emp ->
                            System.out.println(emp.getId() + "  " + emp.getName() + "  " +
                                    emp.getEmail() + "  " + emp.getSalary()));
                    break;

                case 5:
                    System.out.print("ID: ");
                    Employee emp = dao.getEmployee(sc.nextInt());
                    System.out.println(emp != null ? emp.getName() : "Not found");
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
