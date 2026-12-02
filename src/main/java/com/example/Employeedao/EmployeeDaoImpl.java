package com.example.Employeedao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
  public static final String INSERT_QUERY="INSERT INTO EMPLOYEE(ID,NAME,GENDER,SALARY)VALUES(%d,'%s','%s',%d)";
  public static final String DELETE_QUERY="DELETE FROM EMPLOYEE WHERE ID=%d";
  public static final String UPDATE_QUERY="UPDATE EMPLOYEE SET NAME='%s',SALARY=%d WHERE ID=%d";
  public static final String TPRINT_QUERY="SELECT * FROM EMPLOYEE";
   
  
    private static Connection conn;
    static {
     try {
        conn =  DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","tus@2345678");
     } catch (SQLException e) {
       
        e.printStackTrace();
     }
    }
    @Override
    public void deleteEmployeeById(int empId) {
       
       try(Statement stmt= conn.createStatement();) {
        stmt.executeUpdate(String.format(DELETE_QUERY,empId));
       } catch (SQLException e) {
      
        e.printStackTrace();
       }
       
        
    }

    @Override
    public Employee getEmployeeById(int empId) throws SQLException {
      
      Statement stmt = conn.createStatement();
     ResultSet resultSet= stmt.executeQuery("SELECT * FROM EMPLOYEE where id= "+empId);
       Employee ee= new Employee();
     resultSet.next();
        ee.setEmpId(resultSet.getInt(1));
        ee.setName(resultSet.getString(2));
        ee.setGender(resultSet.getString(3));
        ee.setSalary(resultSet.getInt(4));
        return ee;
    }

    @Override
    public void saveEmployee(Employee employee) {
      try(Statement stmt=  conn.createStatement();) {
        stmt.executeUpdate(String.format(INSERT_QUERY, employee.getEmpId(),employee.getName(),employee.getGender(),employee.getSalary())); 
        System.err.println(String.format(INSERT_QUERY, employee.getEmpId(),employee.getName(),employee.getGender(),employee.getSalary()));
      } catch (SQLException e) {
        e.printStackTrace();
      }

        
    }

    @Override
    public void updateEmployee(Employee employee)throws SQLException{
      Statement stmt = conn.createStatement();
         stmt.executeUpdate(String.format(UPDATE_QUERY,employee.getName(),employee.getSalary(),employee.getEmpId()));
    }

    @Override
    public void printAllEmployee() throws SQLException {
      Statement stmt = conn.createStatement();
     ResultSet resultSet= stmt.executeQuery(TPRINT_QUERY);
     while (resultSet.next()) {
      System.out.println("ID ="+resultSet.getInt(1)+"\t Name = "+resultSet.getString(2)+"\t Gender = "+resultSet.getString(3)+"\t  Salary = "+resultSet.getInt(4));

     }
    }

    @Override
    public Employee getEmployeeByName(String Name) throws SQLException {
    Statement stmt = conn.createStatement();
     ResultSet resultSet= stmt.executeQuery("SELECT * FROM EMPLOYEE where Name= '" + Name + "'");
       Employee ee= new Employee();
    while ( resultSet.next()) {
        ee.setEmpId(resultSet.getInt(1));
        ee.setName(resultSet.getString(2));
        ee.setGender(resultSet.getString(3));
        ee.setSalary(resultSet.getInt(4));
    }
      
        return ee;
      
    }

    @Override
    public List<Employee> getAllEmployee() throws SQLException {
      Statement stmt = conn.createStatement();

    ResultSet resultSet = stmt.executeQuery("SELECT * FROM EMPLOYEE");

    List<Employee> list = new ArrayList<>();

    while (resultSet.next()) {

        Employee ee = new Employee();

        ee.setEmpId(resultSet.getInt(1));
        ee.setName(resultSet.getString(2));
        ee.setGender(resultSet.getString(3));
        ee.setSalary(resultSet.getInt(4));

        list.add(ee);
    }

    return list;
    }

}
