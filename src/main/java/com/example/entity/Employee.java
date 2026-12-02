package com.example.entity;

public class Employee {
private  int empId;
private  String name;
private  String gender;
private  int Salary;

public Employee(int empId, String name, String gender, int salary) {
    this.empId = empId;
    this.name = name;
    this.gender = gender;
    Salary = salary;
}





public Employee() {
    //TODO Auto-generated constructor stub
}





public int getEmpId() {
    return empId;
}





public void setEmpId(int empId) {
    this.empId = empId;
}





public String getName() {
    return name;
}





public void setName(String name) {
    this.name = name;
}





public String getGender() {
    return gender;
}





public void setGender(String gender) {
    this.gender = gender;
}





public int getSalary() {
    return Salary;
}





public void setSalary(int salary) {
    Salary = salary;
}





@Override
public String toString() {
    return "Employee [empId=" + empId + ", name=" + name + ", gender=" + gender + ", Salary=" + Salary + "]";
}





public static void main(String[] args) {
    
}
}
