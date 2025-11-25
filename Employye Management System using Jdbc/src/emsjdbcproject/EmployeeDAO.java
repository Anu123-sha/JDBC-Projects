package emsjdbcproject;

import java.util.List;


public interface EmployeeDAO {
    void addEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(int id);
    Employee getEmployee(int id);
    List<Employee> getAllEmployees();
    void batchInsert(List<Employee> employees);
}
