package com.example;
import java.sql.SQLException;
import java.util.List;

import com.example.Employeedao.EmployeeDao;
import com.example.Employeedao.EmployeeDaoImpl;
import com.example.entity.Employee;

public class dbConnection {
    public static void main(String[] args) throws SQLException {
         Employee e=new Employee(10, "kunal", "male", 100000);
        EmployeeDao edao=new EmployeeDaoImpl();
    //    edao.saveEmployee(e);
        // edao.deleteEmployeeById(9);
        // edao.updateEmployee(e);
        //  edao.printAllEmployee();
    //    System.out.println(edao.getEmployeeById(10));
//    System.out.println( edao.getEmployeeByName("Tushar"));
// System.out.println(edao.getAllEmployee());
List<Employee> employees = edao.getAllEmployee();

for (Employee ei : employees) {
    System.out.println(ei);
}
         
			System.out.println("Congrats............");
    }
}
    