package com.example.Employeedao;

import java.sql.SQLException;
import java.util.List;

import com.example.entity.Employee;

public interface EmployeeDao {
public void saveEmployee(Employee employee);
public void updateEmployee(Employee employee)throws SQLException;
public void deleteEmployeeById(int empId);
public Employee getEmployeeById(int empId) throws SQLException;
public void printAllEmployee() throws SQLException;
public Employee getEmployeeByName(String Name) throws SQLException;
public List<Employee> getAllEmployee() throws SQLException;
}
