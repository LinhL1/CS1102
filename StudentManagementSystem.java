/**
 * Assignment 1: Quiz Game (Space theme)
 * Name: Linh Le
 * Date: 7/8/25
**/

import java.util.ArrayList;
import java.util.Scanner;

// Admin Interface 
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int option; 
        boolean program = true;

        System.out.println("Welcome to the Administrator Interface...view the options menu below:");

        while(program){
            System.out.println("\n 1. Add Student\n 2. Update Student\n 3. View Student Details\n 4. View Total Number of Students");
            option = console.nextInt();

            switch(option){
                case 1:
                    studentManagement.addStudent(console);
                    break;
                case 2:
                    studentManagement.updateStudent(console);
                    break;
                case 3:
                    studentManagement.viewStudent(console);
                    break;
                case 4:
                    System.out.println("Total Number of Students: " + studentManagement.getTotalStudents());
                    break;
                default: 
                    System.out.println("Invalid! Please try again.");
            }
        }
        console.close();

    }
}


// Student Management class
class studentManagement {
    private static int totalStudents = 0;

    private static ArrayList<String> studentNames = new ArrayList<>();
    private static ArrayList<String> studentIDs = new ArrayList<>();
    private static ArrayList<Integer> studentAges = new ArrayList<>();
    private static ArrayList<Double> studentGrades = new ArrayList<>();


    // Add NEW student 
    public static void addStudent(Scanner console){
        console.nextLine();

        System.out.print("Enter student name: ");
        String name = console.nextLine();

        String id;
        while(true){
            System.out.print("Enter student ID: ");
            id = console.nextLine();
            if(studentIDs.contains(id)){
                System.out.println("This ID already exists!");
            }else{
                break;
            }
        }

        int age;
        while(true){
            System.out.println("Enter student's age: ");
            
            if(console.hasNextInt()){
                age = console.nextInt();
                if(age >= 1){
                    break;
                 }else{
                    System.out.println("Please enter a vlaid age!");
                    console.nextLine();
                }   
            }
        }

        double grade;
        while(true){
            System.out.print("Enter student's grade: ");
            grade = console.nextInt();
            if(grade >= 0 && grade <= 100){
                break;
            }else{
                System.out.println("Invalid grade!");
                console.nextLine();
            }
        }

        // add alll new student info
        studentNames.add(name);
        studentIDs.add(id);
        studentAges.add(age);
        studentGrades.add(grade);

        // increment total students 
        totalStudents++;

        System.out.println("Succesfully added new student!");
    }

    // Update student information
    public static void updateStudent(Scanner console){
        console.nextLine();

        while (true) {
        System.out.print("Enter student ID to update: ");
        String id = console.nextLine();

        if (studentIDs.contains(id)) {
            int index = studentIDs.indexOf(id);

            System.out.print("Enter updated student name: ");
            String name = console.nextLine();

            int age;
            while (true) {
                System.out.print("Enter student's updated age: ");
                if (console.hasNextInt()) {
                    age = console.nextInt();
                    console.nextLine(); 

                    if (age >= 1) {
                        break;
                    } else {
                        System.out.println("Please enter a valid age!");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a numeric age.");
                    console.nextLine(); 
                }
            }

            double grade;
            while (true) {
                System.out.print("Enter student's updated grade: ");
                if (console.hasNextDouble()) {
                    grade = console.nextDouble();
                    console.nextLine();

                    if (grade >= 0 && grade <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid grade! Must be between 0 and 100.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a numeric grade.");
                    console.nextLine(); 

                }
            }

            // update student info
            studentNames.set(index, name);
            studentAges.set(index, age);
            studentGrades.set(index, grade);

            System.out.println("Student updated successfully!");
            break; 

        } else {
            System.out.println("Student ID not found. Please try again.");
        }
    }
    }

    // View student details
    public static void viewStudent(Scanner console){
        console.nextLine();

        String id;
        while(true){
            System.out.print("Enter student ID: ");
            id = console.nextLine();
            if(studentIDs.contains(id)){
                int index = studentIDs.indexOf(id);

                System.out.println("----------Student matched--------");
                System.out.println();
                System.out.println("Name: " + studentNames.get(index));
                System.out.println("Age: " + studentAges.get(index));
                System.out.println("Grade: " + studentGrades.get(index));
                break;
            }else{
              System.out.println("This ID has no student matches!");
            }
        }
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}