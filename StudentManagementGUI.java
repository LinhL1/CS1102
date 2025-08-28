/**
 * Assignment 7: Student Management System GUI
 * Name: Linh Le
 * Date: 8/3/25
**/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentManagementGUI{
    // declare instance variables 
    private ArrayList<String> students;
    private ArrayList<String> courses;
    private JFrame mainFrame;
    private JPanel panel;

    JComboBox<String> courseDropdown;
    JComboBox<String> studentDropdown;

    private ArrayList<ArrayList<String>> enrollmentList; 
    private ArrayList<ArrayList<String>> gradesList;    


    public void initializeGUI(){
        // initalize students lists (with some mock data)
        students = new ArrayList<>();
        students.add("Linh");
        students.add("Lynn");
        students.add("Linda");

        // initalize courses lists (with some mock data)
        courses = new ArrayList<>();
        courses.add("Calculus");
        courses.add("English");
        courses.add("Art");

        // initialize courseDropdown and studentDropdown drop down lists
        courseDropdown  = new JComboBox<>(courses.toArray(new String[0]));
        studentDropdown = new JComboBox<>(students.toArray(new String[0]));

        enrollmentList = new ArrayList<>();
        gradesList = new ArrayList<>();

        // to create empty array lists to store enrollment and grade details for each student
        for (int i=0; i<students.size(); i++) {
            enrollmentList.add(new ArrayList<>()); 
            gradesList.add(new ArrayList<>());    
        }

        mainFrame = new JFrame();
        panel = new JPanel();
 
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(192,209, 203));


        // To create header for student management system
        JLabel title = new JLabel("Welcome to the Student Management System", SwingConstants.CENTER);
        title.setFont(new Font("Areil", Font.BOLD, 25));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0)); 
        title.setOpaque(true);
        title.setBackground(new Color(107, 152, 136));
        title.setForeground(new Color(252, 252, 252));


        mainFrame.add(title, BorderLayout.NORTH);

        mainFrame.setTitle("Student Managment System");
        mainFrame.add(panel, BorderLayout.CENTER);
        mainFrame.setSize(750, 400); 
        mainFrame.setLocationRelativeTo(null); // Center on screen
        mainFrame.setVisible(true); // Make the window visible


        // Create main action buttons
        JButton studentManageBtn = new JButton("Student Managment");
        JButton courseEnrollmentBtn = new JButton("Course Enrollment");
        JButton gradeManageBtn = new JButton("Grade Managment");

        studentManageBtn.setPreferredSize(new Dimension(160, 50));
        studentManageBtn.setBackground(new Color(252, 252, 252));
        courseEnrollmentBtn.setPreferredSize(new Dimension(150, 50));
        courseEnrollmentBtn.setBackground(new Color(252, 252, 252));
        gradeManageBtn.setPreferredSize(new Dimension(150, 50));
        gradeManageBtn.setBackground(new Color(252, 252, 252));

        panel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));
        panel.add(studentManageBtn);
        panel.add(courseEnrollmentBtn);
        panel.add(gradeManageBtn);


        ///////////////////// Student Management ////////////////////

        studentManageBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               panel.removeAll(); // clear the panel 

               // Create student Management options (buttons)
               JButton addStudentButton = new JButton("Add Student");
               JButton updateStudentButton = new JButton("Update Student");
               JButton viewStudentsButton = new JButton("View Students");
               JButton backButton = new JButton("Back");
               backButton.setBackground(new Color(250,128,114));

               panel.add(addStudentButton);
               panel.add(Box.createVerticalStrut(10));
               panel.add(updateStudentButton);
               panel.add(Box.createVerticalStrut(10));
               panel.add(viewStudentsButton);
               panel.add(Box.createVerticalStrut(20));
               panel.add(backButton);

               // display updated changes 
               panel.revalidate();
               panel.repaint();

            
            // Adding new student 
            addStudentButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
        
                String newStudent = JOptionPane.showInputDialog(mainFrame, "Enter new student name:");
                if (newStudent != null && !newStudent.trim().isEmpty()) {
                    students.add(newStudent.trim());
                    studentDropdown.setModel(new DefaultComboBoxModel<>(students.toArray(new String[0]))); // update the lists
                    JOptionPane.showMessageDialog(mainFrame, newStudent + " added successfully!");

                    enrollmentList.add(new ArrayList<>());  // create courses list for the new student
                    gradesList.add(new ArrayList<>());      // create grades list for the new student

                    
                }
            }
            });

            // Updating student name 
            updateStudentButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    panel.removeAll();

                    JLabel selectLabel = new JLabel("Select Student to Update:");
                    JComboBox<String> studentSelect = new JComboBox<>(students.toArray(new String[0]));

                    JLabel newNameLabel = new JLabel("Enter New Name:");
                    JTextField newNameField = new JTextField(15);

                    JButton updateBtn = new JButton("Update");
                    JButton backBtn = new JButton("Back");
                    backBtn.setBackground(new Color(250,128,114));


                    panel.setLayout(new FlowLayout(FlowLayout.CENTER));
                    panel.add(selectLabel);
                    panel.add(studentSelect);
                    panel.add(newNameLabel);
                    panel.add(newNameField);
                    panel.add(updateBtn);
                    panel.add(backBtn);

                    panel.revalidate();
                    panel.repaint();

                    // Takes in UPDATED student info + displays sucess message 
                    updateBtn.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent ev) {
                            int index = studentSelect.getSelectedIndex();
                            String newName = newNameField.getText().trim();

                            // inout validation to ensure there is a valid input (no null)
                            if (!newName.isEmpty()) {
                                students.set(index, newName); // Update in the list
                                studentDropdown.setModel(new DefaultComboBoxModel<>(students.toArray(new String[0]))); // Update dropdown
                                JOptionPane.showMessageDialog(mainFrame, "Student updated successfully!");
                            } else {
                                JOptionPane.showMessageDialog(mainFrame, "Name cannot be empty.");
                            }
                        }
                    });

                    // back button to return to Student Management screen
                    backBtn.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent ev) {
                            panel.removeAll();
                            panel.setLayout(new FlowLayout(FlowLayout.CENTER));
                            panel.add(addStudentButton);
                            panel.add(updateStudentButton);
                            panel.add(viewStudentsButton);
                            panel.add(backButton);
                            panel.revalidate();
                            panel.repaint();
                        }
                    });
                }
            });

        // View student info: Student name, student enrolled courses, student grades
        viewStudentsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel.removeAll();

                String[] columnNames = {"Student Name", "Courses", "Grades"}; // Column names
                String[][] data = new String[students.size()][3]; // to store student data (Name, Courses, Grades)
                for (int i = 0; i < students.size(); i++) {
                    data[i][0] = students.get(i);

                    ArrayList<String> coursesForStudent = enrollmentList.get(i);
                    ArrayList<String> gradesForStudent = gradesList.get(i);

                    // combine courses and grades into strings
                    data[i][1] = String.join(", ", coursesForStudent);
                    data[i][2] = String.join(", ", gradesForStudent);
                }


                JLabel studentTitle = new JLabel("Current Students", SwingConstants.CENTER);
                studentTitle.setFont(new Font("Arial", Font.BOLD,18));
                studentTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));


                JTable studentTable = new JTable(data, columnNames);

                JButton backBtn = new JButton("Back");
                backBtn.setBackground(new Color(250,128,114));

                panel.setLayout(new BorderLayout());
                panel.add(studentTitle, BorderLayout.NORTH);
                JScrollPane tableScrollPane = new JScrollPane(studentTable);
                panel.add(tableScrollPane, BorderLayout.CENTER);
                panel.add(backBtn, BorderLayout.SOUTH);

                panel.revalidate();
                panel.repaint();

                // back button to return to Student Management 
                backBtn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        panel.removeAll();
                        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
                        panel.add(addStudentButton);
                        panel.add(updateStudentButton);
                        panel.add(viewStudentsButton);
                        panel.add(backButton);
                        panel.revalidate();
                        panel.repaint();
                    }
                });
            }
        });

        // Back button to return to main menu
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                panel.removeAll();
                panel.setLayout(new FlowLayout(FlowLayout.CENTER));
                panel.add(studentManageBtn);
                panel.add(courseEnrollmentBtn);
                panel.add(gradeManageBtn);
                panel.revalidate();
                panel.repaint();
            }
        });
    }
});


//////////////////// Course Enrollment Managment ////////////////////////////////
    courseEnrollmentBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               panel.removeAll();

               JLabel courseLabel = new JLabel("Select Course:");

               JLabel studentLabel = new JLabel("Select Student:");
           
               JButton enrollButton = new JButton("Enroll");
               JButton backButton = new JButton("Back");
               backButton.setBackground(new Color(250,128,114));

                // add to panel
                panel.add(courseLabel);
                panel.add(courseDropdown);
                panel.add(Box.createVerticalStrut(10));
                panel.add(studentLabel);
                panel.add(studentDropdown);
                panel.add(Box.createVerticalStrut(20));
                panel.add(enrollButton);
                panel.add(Box.createVerticalStrut(10));
                panel.add(backButton);

                // to ensure updates are displayed 
                panel.revalidate();
                panel.repaint(); // displays panel


               // Enroll Student Button + actions
               enrollButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    String selectedCourse = (String) courseDropdown.getSelectedItem();
                    int studentIndex = studentDropdown.getSelectedIndex();

                    ArrayList<String> studentCourses = enrollmentList.get(studentIndex);
                    ArrayList<String> studentGrades = gradesList.get(studentIndex);

                    if (!studentCourses.contains(selectedCourse)) {
                        studentCourses.add(selectedCourse);
                        studentGrades.add("0");  // Default grade on enrollment is set to 0
                        JOptionPane.showMessageDialog(panel, students.get(studentIndex) + " enrolled in " + selectedCourse);
                    } else {
                        JOptionPane.showMessageDialog(panel, students.get(studentIndex) + " is already enrolled in " + selectedCourse);
                    }
                }
             });

               // Back button returns to main menu
               backButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    panel.removeAll();
                    panel.setLayout(new FlowLayout(FlowLayout.CENTER));

                    panel.add(studentManageBtn);
                    panel.add(courseEnrollmentBtn);
                    panel.add(gradeManageBtn);

                    panel.revalidate();
                    panel.repaint();
                }

            });
        }
    });


//////////////////////////////// Grade Management ////////////////////////////////////////
 gradeManageBtn.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        panel.removeAll();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));

        JLabel selectStudentLabel = new JLabel("Select Student:");
        JComboBox<String> gradeStudentDropdown = new JComboBox<>(students.toArray(new String[0]));
        
        JLabel enrolledCoursesLabel = new JLabel("Enrolled Courses (Grade):");
        DefaultListModel<String> courseListModel = new DefaultListModel<>();
        JList<String> enrolledCoursesList = new JList<>(courseListModel);
        enrolledCoursesList.setVisibleRowCount(5);
        enrolledCoursesList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane courseScrollPane = new JScrollPane(enrolledCoursesList);

        JLabel gradeLabel = new JLabel("Assign/Update Grade:");
        JTextField gradeInputField = new JTextField(5);

        JButton assignGradeButton = new JButton("Assign Grade");
        JButton backButton = new JButton("Back");
        backButton.setBackground(new Color(250,128,114));

        panel.add(selectStudentLabel);
        panel.add(gradeStudentDropdown);
        panel.add(Box.createVerticalStrut(10));
        panel.add(enrolledCoursesLabel);
        panel.add(courseScrollPane);
        panel.add(Box.createVerticalStrut(10));
        panel.add(gradeLabel);
        panel.add(gradeInputField);
        panel.add(assignGradeButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(backButton);

        // method to update course list display based on selected student
        Runnable updateCourseList = () -> {
            courseListModel.clear(); // clears existing contents, so no duplicates 
            int studentIndex = gradeStudentDropdown.getSelectedIndex();
            ArrayList<String> studentCourses = enrollmentList.get(studentIndex);
            ArrayList<String> studentGrades = gradesList.get(studentIndex);

            for (int i=0; i<studentCourses.size(); i++) {
                String course = studentCourses.get(i);
                String grade = studentGrades.get(i);
                courseListModel.addElement(course + " Grade: " + grade);
            }
        };

        // populate course list
        updateCourseList.run();

        // update course list when selected student changes
        gradeStudentDropdown.addActionListener(ev -> updateCourseList.run());

        // Assign grade to the selected course
        assignGradeButton.addActionListener(ev -> {
            int studentIndex = gradeStudentDropdown.getSelectedIndex();
            int selectedCourseIndex = enrolledCoursesList.getSelectedIndex();
            String newGrade = gradeInputField.getText().trim();

            if (selectedCourseIndex == -1) {
                JOptionPane.showMessageDialog(mainFrame, "Please select a course to assign a grade.");
                return;
            }
            if (newGrade.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Please enter a grade.");
                return;
            }

            // Update grade in gradesList and display sucess message 
            gradesList.get(studentIndex).set(selectedCourseIndex, newGrade);
            JOptionPane.showMessageDialog(mainFrame, "Grade updated successfully!");

            // Refresh course list display
            updateCourseList.run();
        });

        // back button returns to main menu
        backButton.addActionListener(ev -> {
            panel.removeAll();
            panel.setLayout(new FlowLayout(FlowLayout.CENTER));
            panel.add(studentManageBtn);
            panel.add(courseEnrollmentBtn);
            panel.add(gradeManageBtn);
            panel.revalidate();
            panel.repaint();
        });

        // Ensure updates are displayed
        panel.revalidate();
        panel.repaint();
    }
});
}// initailizeGui

    public static void main(String[] args) {
        StudentManagementGUI myGui = new StudentManagementGUI();
        myGui.initializeGUI(); // set up GUI
    }
}
