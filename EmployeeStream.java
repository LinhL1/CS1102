/**
 * Assignment 8: Employee Data Processing
 * Name: Linh Le
 * Date: 8/9/25
**/
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.Comparator;


public class EmployeeStream{
    
    public static void main(String[] args) {
        // Mock Employee data set
        List<Employee> employeeList = List.of(
            new Employee("Kathleen", "Design", 20, 40000),
            new Employee("Jim", "Marketing", 40, 80000),
            new Employee("Emma", "Engineer", 50, 90000),
            new Employee("Andy", "Management", 28, 85000),
            new Employee("Joe", "Design", 50, 60000)
        );
        

        // Function: takes an employee object as input
        // Returns the employee's name and department as a concatenated string
        EmployeeInfo nameDeptFunction = (e) -> e.getName() + " - " + e.getDepartment();


       // Creates a list of Strings with the name and department of employees concatenated 
        List<String> nameDeptList = employeeList.stream()
            .map(e -> nameDeptFunction.employeeData(e)) 
            .collect(Collectors.toList());

        // Print the concatenated List
        System.out.println("-----------------------------------");
        System.out.println("List of Employee names & Departement: ");
        for(int i=0; i<nameDeptList.size(); i++){
            System.out.println(nameDeptList.get(i));
        }

        // Calculates the average salary of all employees
        // Utilizes stream's mapToDouble() and average()
        // OptionalDouble since the average may not exist if given empty list
        OptionalDouble avgSalary = employeeList.stream().mapToDouble(e -> e.getSalary()).average();

        System.out.println("-----------------------------------");
        System.out.println("Average salary of all employees: " + avgSalary);

        // Filter employees by age (age > 30)
        List<Employee> filteredAgeList = employeeList.stream().filter(e -> e.getAge() > 30).collect(Collectors.toList());

        // Employees filtered: only employees age > 30
        System.out.println("-----------------------------------");
        System.out.println("List of filtered Employees (Over age 30): ");
        for(int i=0; i<filteredAgeList.size(); i++){
            System.out.println(filteredAgeList.get(i).toString());
        }

        // Find the employee with the highest salary
        // Utilizes max() and Comparator()
        System.out.println("-----------------------------------");
        // comparator to compare each employees salary and find the max salary 
        Employee maxSalary = employeeList.stream().max(Comparator.comparingDouble(Employee::getSalary)).get();
        System.out.println("Employee with the highest salary: " + maxSalary.getName() + "\nSalary: $" + maxSalary.getSalary());

        // Find the employee with the lowest salary
        // Utilizes min() and Comparator()
        System.out.println("-----------------------------------");
        // comparator to compare each employees salary and find the min salary 
        Employee minSalary = employeeList.stream().min(Comparator.comparingDouble(Employee::getSalary)).get();
        System.out.println("Employee with the lowest salary: " + minSalary.getName() + "\nSalary: $" + minSalary.getSalary());
        System.out.println();
    }
}

class Employee{
        private String name;
        private String department;
        private int age;
        private double salary;

        // Employee object constructor 
        public Employee(String n, String d, int a, double s){
            name = n;
            department = d;
            age = a;
            salary = s;
        }

        // Getters 
        public String getName(){
            return name;
        }
        public String getDepartment(){
            return department;
        }
        public int getAge(){
            return age;
        }
        public double getSalary(){
            return salary;
        }

        public String toString(){
            return name + " ";
        }

    }

// function interface
// Returns a String and takes in an Employee object 
@FunctionalInterface
interface EmployeeInfo {
        
    String employeeData(Employee e);
        
}
