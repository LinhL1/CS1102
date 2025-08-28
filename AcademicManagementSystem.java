/**
 * Assignment 5: Student & Academic Management System
 * Name: Linh Le
 * Date: 7/20/25
**/

import java.util.ArrayList;
import java.util.Scanner;

public class AcademicManagementSystem{
    public static void main(String[] args){

        ArrayList<Student> allStudents = new ArrayList<>();
        Scanner console = new Scanner(System.in);
        boolean run = true;

        // Administator interface 
        while(run){
            System.out.println("Select An Administration Action Options:");
            System.out.println("1. Add new course");
            System.out.println("2. Enroll student");
            System.out.println("3. Assign grades");
            System.out.println("4. Calculate overall course grade");
            System.out.println("5. Quit");

            int selection = console.nextInt();
            console.nextLine();

            switch(selection){
                case 1:
                    System.out.println("Enter course name: ");
                    String courseName = console.nextLine();
                    System.out.println("Enter course code: ");
                    String courseCode = console.nextLine();
                    System.out.print("Enter maximum capacity: ");
                    int max = console.nextInt();

                    CourseManagement.addCourse(courseName, courseCode, max);
                    System.out.println("Sucessfully added course!");
                    System.out.println();
                
                    break;
                case 2:
                    Student student = null;
                    
                    System.out.println("Enter student name: ");
                    String studentName = console.nextLine();

                    for (Student s : allStudents) {
                        if (s.getName().equalsIgnoreCase(studentName)) {
                            student = s;
                            break;
                        }
                    }
                    
                    if(student == null){
                        System.out.println("Enter student ID: ");
                        String studentID = console.nextLine();

                        student = new Student(studentName, studentID);
                        allStudents.add(student);
                    }
            

                    ArrayList<Course> courses = CourseManagement.getCourseList();

                    System.out.println("Select a course to enroll in: ");
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println((i + 1) + ". " + courses.get(i).getCourseName());
                    }

                    int courseIndex = console.nextInt() - 1;
                
                        if (courseIndex >= 0 && courseIndex < courses.size()) {
                            Course selectedCourse = courses.get(courseIndex);
                            CourseManagement.enrollStudent(student, selectedCourse);
                        } else {
                            System.out.println("Invalid course selection");
                            System.out.println();

                            break;
                        }

                    Course selectedCourse = courses.get(courseIndex);
                    System.out.println();

                    break;
                case 3:
                    System.out.println("Select a student to assign grade:");
                    for (int i = 0; i < allStudents.size(); i++) {
                        System.out.println((i + 1) + ". " + allStudents.get(i).getName());
                    }
                    int studentIndex = console.nextInt() - 1;

                    if (studentIndex < 0 || studentIndex >= allStudents.size()) {
                         System.out.println("Invalid student selection.");
                         System.out.println();
                        break;
                    }

                    console.nextLine();
                    Student selectedStudent = allStudents.get(studentIndex);

                    ArrayList<Course> enrolledCourses = selectedStudent.getEnrolledCourses();

                    if (enrolledCourses.isEmpty()) {
                        System.out.println("Student is not enrolled in any courses.");
                    }
                    
                    System.out.println("Select a course to assign grade: ");
                    for (int i = 0; i < enrolledCourses.size(); i++) {
                        System.out.println((i + 1) + ". " + enrolledCourses.get(i).getCourseName());
                    }
                    int courseToGrade = console.nextInt() - 1;
                    if (courseToGrade < 0 || courseToGrade >= enrolledCourses.size()) {
                         System.out.println("Invalid course selection.");
                        break;
                    }
                    console.nextLine();

                    System.out.println("Enter grade: ");
                    double grade = console.nextDouble();
                    if (grade < 0.0 || grade > 100.0){
                        System.out.println("Invalid grade input.");
                        break;
                    }
                    console.nextLine();

                    Course courseForGrade = enrolledCourses.get(courseToGrade);
                    CourseManagement.assignGrade(selectedStudent, courseForGrade, grade);
                    System.out.println();

                    break;

                case 4:
                    System.out.println("Select a student to calculate overall grade:");
                    for (int i = 0; i < allStudents.size(); i++) {
                        System.out.println((i + 1) + ". " + allStudents.get(i).getName());
                    }
                    studentIndex = console.nextInt() - 1;

                    if (studentIndex < 0 || studentIndex >= allStudents.size()) {
                         System.out.println("Invalid student selection.");
                        break;
                    }

                    console.nextLine();

                    selectedStudent = allStudents.get(studentIndex);
                    CourseManagement.calculateOverallGrade(selectedStudent);
                    System.out.println();

                    break;
                case 5:
                    System.out.println("Closing program");
                    run = false;
                    break;
                default:
                    System.out.println("Invalid, please try again!");
            }
        }
        console.close();
    }
}
/**
 * Student class: Represent a student, stores student info such as name, ID, enrolled courses, 
 * and course grades.
 * Includes methods to manage course enrollment and assigning grades
 */
class Student{
    private String name;
    private String ID;
    private int numOfEnrolledCourses;
    private ArrayList<Course> enrolledCourses;
    private ArrayList<Double> courseGrades;

    // Student object constructor 
    public Student(String n, String id){
        name = n;
        ID = id;
        numOfEnrolledCourses = 0;
        enrolledCourses = new ArrayList<>();
        courseGrades = new ArrayList<>();
    }

    // Student getters
    public String getName(){
        return name;
    }
    public String getID(){
        return ID;
    }
    public int getNumOfEnrolledCourses(){
        return numOfEnrolledCourses;
    }
    public ArrayList<Course> getEnrolledCourses(){
        return enrolledCourses;
    }
    public ArrayList<Double> getCourseGrades(){
        return courseGrades;
    }
    

    // Student setters 
    public void setName(String n){
        name = n;
    }
    public void setID(String id){
        ID = id;
    }

    // Method to enroll student in course
    public void enrollInCourse(Course c){
        if(!enrolledCourses.contains(c)){
            enrolledCourses.add(c);
            courseGrades.add(0.0);
            numOfEnrolledCourses++;
            System.out.println("Successfully enrolled!");
        }else{
            System.out.println("Already enrolled in this course!");
        }
    }

    // Method to assign a grade to course
    public void assignGrade(Course c, double grade){
        int index = enrolledCourses.indexOf(c);

        if(index != -1){
            courseGrades.set(index, grade);
        }else{
            System.out.println("Error! Student not enrolled");
        }
    }
}

/**
 * Course class: Represents a course, stores course info and details such as name, code, max capacity
 * 
 * Tracks the total number of students enrolled in specific courses 
 * Tracks the total number of students enrolled in ALL courses 
 * 
 * Methods to get course details and update course info
 */
class Course{
    private String courseName; 
    private String courseCode; 
    private int max; 
    private int currentlyEnrolled = 0; // Variable to track number of students currently enrolled 
    private static int totalEnrolledStudents = 0; // Static variable to track total number of enrolled students

    // Course object constructor 
    Course(String name, String code, int m){
        courseName = name; 
        courseCode = code; 
        max = m;
    }

    public void incrementEnrollment() {
        currentlyEnrolled++;
        totalEnrolledStudents++;
    }

    // Course getters 
    public static int getTotalEnrolledStudents(){
        return totalEnrolledStudents;
    }
    public String getCourseName(){
        return courseName;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public int getMax(){
        return max;
    }
    public int getCurrentEnrollment(){
        return currentlyEnrolled;
    }

    // Course setters
    public void setCourseName(String n){
        courseName = n;
    }
    public void setCourseCode(String code){
        courseCode = code;
    }
    public void setMax(int m){
        max = m;
    }

}

/**
 * Course management class: Handles management of courses and grading 
 * 
 * Methods to add new courses to list, enroll students, assign grades, and caclulate overall grade
 *  
 */
class CourseManagement{
    private static ArrayList<Course> coursesList = new ArrayList<>(); // Static list to store all courses the system
    private static double overallGrade; // Static variable to store initial student overall grade 


    // CourseManagement getter
    public static ArrayList<Course> getCourseList(){
        return coursesList;
    }

    // Method to add a course: name, course code and max capacity 
    public static void addCourse(String name, String code, int m){
        Course course = new Course(name, code, m);

        coursesList.add(course);
    }

    // Method to enroll student into specific course 
    public static void enrollStudent(Student student, Course course){
        if(course.getCurrentEnrollment() < course.getMax()){
            student.enrollInCourse(course);
            course.incrementEnrollment();
            System.out.println("Student has been successfully enrolled in " + course.getCourseName());

        }else{
            System.out.println("Course is full!");
        }
    }

    // Method to assign grade to student in specific course 
    public static void assignGrade(Student student, Course course, double grade){
        student.assignGrade(course, grade); 
    }

    // Method to calculate overall courses grade for given student 
    public static double calculateOverallGrade(Student student){
        double sum = 0;
        ArrayList<Double> studentGrades = student.getCourseGrades();

        // Validation check if no grades available 
        if(studentGrades.isEmpty()){
            System.out.println("No grades");
            return 0.0;
        }

        for(int i=0; i<studentGrades.size(); i++){
            sum += studentGrades.get(i);
        }

        overallGrade = sum / studentGrades.size();
        System.out.println("Overall grade for " + student.getName() + ": " + overallGrade);

        return overallGrade;
    }

}