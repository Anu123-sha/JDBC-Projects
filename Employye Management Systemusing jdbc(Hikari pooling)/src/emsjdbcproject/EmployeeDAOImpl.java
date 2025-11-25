package emsjdbcproject;

import java.sql.*;
import java.util.*;
import emsjdbcproject.Employee;
import emsjdbcproject.EmployeeDAO;
import emsjdbcproject.DBConnection;
import java.util.Scanner;
import emsjdbcproject.EmployeeDAOImpl;
import emsjdbcproject.AuthService;



public class EmployeeDAOImpl implements EmployeeDAO {

    // Add employee
    public void addEmployee(Employee emp) {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setDouble(4, emp.getSalary());

            ps.executeUpdate();
            System.out.println("Employee added!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate ID or Email!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update employee
    public void updateEmployee(Employee emp) {
        String query = "UPDATE employees SET name=?, email=?, salary=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setDouble(3, emp.getSalary());
            ps.setInt(4, emp.getId());

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Employee updated!" : "Employee not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete employee
    public void deleteEmployee(int id) {
        String query = "DELETE FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ? "Employee deleted!" : "Employee not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get one employee
    public Employee getEmployee(int id) {
        String query = "SELECT * FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Batch insert employees
    public void batchInsert(List<Employee> employees) {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            con.setAutoCommit(false);

            for (Employee e : employees) {
                ps.setInt(1, e.getId());
                ps.setString(2, e.getName());
                ps.setString(3, e.getEmail());
                ps.setDouble(4, e.getSalary());
                ps.addBatch();
            }

            ps.executeBatch();
            con.commit();
            System.out.println("Batch insert successful!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
