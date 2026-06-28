package student.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class StudentSystemFrame extends JFrame {

    // Storage arrays mimicking a database layer
    private ArrayList<String> studentList;
    private ArrayList<String> courseList;
    private ArrayList<String> enrollmentRecords; // Stores "StudentID:CourseName:Grade"

    // Graphical components for data entry and interaction
    private JTextField studentNameField;
    private JTextField studentIdField;
    private JComboBox<String> studentUpdateComboBox;
    private JTextField updateNameField;
    
    private JComboBox<String> courseDropdown;
    private JComboBox<String> studentEnrollDropdown;
    
    private JComboBox<String> studentGradeDropdown;
    private JComboBox<String> courseGradeDropdown;
    private JTextField gradeField;

    private JTable viewTable;
    private DefaultTableModel tableModel;

    public StudentSystemFrame() {
        // Initialize internal system memory links
        studentList = new ArrayList<>();
        courseList = new ArrayList<>();
        enrollmentRecords = new ArrayList<>();

        // Seed initial reference values for courses
        courseList.add("Introduction to Java");
        courseList.add("Database Management Systems");
        courseList.add("Software Engineering Principles");

        // Set up the main application frame parameters
        setTitle("University Student Management and Grade System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Create main layout sections
        JPanel controlPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        JPanel viewPanel = new JPanel(new BorderLayout(5, 5));
        
        // Define unified fonts and themes
        Font titleFont = new Font("Arial", Font.BOLD, 14);
        Color lightBlue = new Color(230, 240, 250);

        // ==========================================
        // 1. MODULE ONE: STUDENT RECORD MANAGEMENT
        // ==========================================
        JPanel studentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        studentPanel.setBackground(lightBlue);
        
        JLabel studentSectionLabel = new JLabel("Student Management: ");
        studentSectionLabel.setFont(titleFont);
        studentPanel.add(studentSectionLabel);

        studentPanel.add(new JLabel("ID:"));
        studentIdField = new JTextField(6);
        studentPanel.add(studentIdField);

        studentPanel.add(new JLabel("Name:"));
        studentNameField = new JTextField(12);
        studentPanel.add(studentNameField);

        JButton addStudentButton = new JButton("Add Student");
        studentPanel.add(addStudentButton);

        studentPanel.add(new JSeparator(SwingConstants.VERTICAL));

        studentPanel.add(new JLabel("Select Student:"));
        studentUpdateComboBox = new JComboBox<>();
        studentUpdateComboBox.addItem("No Students");
        studentPanel.add(studentUpdateComboBox);

        studentPanel.add(new JLabel("New Name:"));
        updateNameField = new JTextField(12);
        studentPanel.add(updateNameField);

        JButton updateStudentButton = new JButton("Update Name");
        studentPanel.add(updateStudentButton);
        
        controlPanel.add(studentPanel);

        // ==========================================
        // 2. MODULE TWO: COURSE ENROLLMENT MANAGEMENT
        // ==========================================
        JPanel enrollmentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        JLabel enrollSectionLabel = new JLabel("Course Enrollment:  ");
        enrollSectionLabel.setFont(titleFont);
        enrollmentPanel.add(enrollSectionLabel);

        enrollmentPanel.add(new JLabel("Select Course:"));
        courseDropdown = new JComboBox<>();
        for (String course : courseList) {
            courseDropdown.addItem(course);
        }
        enrollmentPanel.add(courseDropdown);

        enrollmentPanel.add(new JLabel("Select Student Eligible:"));
        studentEnrollDropdown = new JComboBox<>();
        studentEnrollDropdown.addItem("No Eligible Students");
        enrollmentPanel.add(studentEnrollDropdown);

        JButton enrollButton = new JButton("Enroll Student");
        enrollmentPanel.add(enrollButton);
        
        controlPanel.add(enrollmentPanel);

        // ==========================================
        // 3. MODULE THREE: GRADE ASSIGNMENT MANAGEMENT
        // ==========================================
        JPanel gradePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        gradePanel.setBackground(lightBlue);
        
        JLabel gradeSectionLabel = new JLabel("Grade Management:   ");
        gradeSectionLabel.setFont(titleFont);
        gradePanel.add(gradeSectionLabel);

        gradePanel.add(new JLabel("Select Student:"));
        studentGradeDropdown = new JComboBox<>();
        studentGradeDropdown.addItem("No Students");
        gradePanel.add(studentGradeDropdown);

        gradePanel.add(new JLabel("Select Enrolled Course:"));
        courseGradeDropdown = new JComboBox<>();
        courseGradeDropdown.addItem("No Enrolled Courses");
        gradePanel.add(courseGradeDropdown);

        gradePanel.add(new JLabel("Enter Grade:"));
        gradeField = new JTextField(5);
        gradePanel.add(gradeField);

        JButton assignGradeButton = new JButton("Assign Grade");
        gradePanel.add(assignGradeButton);
        
        controlPanel.add(gradePanel);

        // ==========================================
        // 4. MODULE FOUR: DISPLAY CONTROLS
        // ==========================================
        JPanel displayActionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton refreshButton = new JButton("View Student Details and Refresh List");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        displayActionPanel.add(refreshButton);
        controlPanel.add(displayActionPanel);

        // Add grouped control configurations to upper frame region
        add(controlPanel, BorderLayout.NORTH);

        // ==========================================
        // 5. MODULE FIVE: CENTRAL DATA VIEW TABLE
        // ==========================================
        String[] columns = {"Student ID", "Student Name", "Course Registered", "Assigned Grade"};
        tableModel = new DefaultTableModel(columns, 0);
        viewTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(viewTable);
        
        viewPanel.add(new JLabel("Master Registry Ledger View", SwingConstants.CENTER), BorderLayout.NORTH);
        viewPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(viewPanel, BorderLayout.CENTER);

        // ==========================================
        // EVENT HANDLING IMPLEMENTATION SECTION
        // ==========================================

        // Action listener for adding a student record
        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                String idText = studentIdField.getText().trim();
                String nameText = studentNameField.getText().trim();

                // Error Handling Input Validation
                if (idText.isEmpty() || nameText.isEmpty()) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, 
                            "Validation Error: Both Student ID and Name fields must be filled.", 
                            "Input Submission Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Check for duplicate student identifier entries
                for (String record : studentList) {
                    if (record.startsWith(idText + " - ")) {
                        JOptionPane.showMessageDialog(StudentSystemFrame.this, 
                                "Database Constraint: A student with this specific ID code already exists.", 
                                "Data Entry Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                String compositeEntry = idText + " - " + nameText;
                studentList.add(compositeEntry);
                
                // Clear inputs and trigger runtime structural view shifts
                studentIdField.setText("");
                studentNameField.setText("");
                updateAllDropdowns();
                refreshTableDisplay();
                
                JOptionPane.showMessageDialog(StudentSystemFrame.this, "Success: Student record added locally.");
            }
        });

        // Action listener for changing a student identifier name string
        updateStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                int selectedIndex = studentUpdateComboBox.getSelectedIndex();
                String newName = updateNameField.getText().trim();

                if (studentList.isEmpty() || selectedIndex < 0) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Selection Error: No valid student record targeted.", "Execution Blocked", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (newName.isEmpty()) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Validation Error: Alternative name text box cannot be left blank.", "Input Submission Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String selectedRecord = studentUpdateComboBox.getItemAt(selectedIndex);
                String idPrefix = selectedRecord.split(" - ")[0];
                
                // Modify primary data cache entry tracking positionally
                for (int i = 0; i < studentList.size(); i++) {
                    if (studentList.get(i).startsWith(idPrefix + " - ")) {
                        studentList.set(i, idPrefix + " - " + newName);
                        break;
                    }
                }

                updateAllDropdowns();
                refreshTableDisplay();
                updateNameField.setText("");
                JOptionPane.showMessageDialog(StudentSystemFrame.this, "Success: Information altered on system files.");
            }
        });

        // Action listener for establishing a course registration link
        enrollButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (studentList.isEmpty() || studentEnrollDropdown.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Selection Error: An active student must be picked for insertion.", "Processing Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String selectedStudent = (String) studentEnrollDropdown.getSelectedItem();
                String selectedCourse = (String) courseDropdown.getSelectedItem();
                String studentId = selectedStudent.split(" - ")[0];

                // Verify structural rules preventing class enrollment replication
                for (String ledgerItem : enrollmentRecords) {
                    if (ledgerItem.startsWith(studentId + ":" + selectedCourse + ":")) {
                        JOptionPane.showMessageDialog(StudentSystemFrame.this, "Rule Conflict: This student is already cataloged in this class module.", "Operation Disallowed", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }

                // Add enrollment connection string with unassigned placeholder grade status
                enrollmentRecords.add(studentId + ":" + selectedCourse + ":Not Assigned");
                refreshTableDisplay();
                updateCourseGradeDropdown();
                
                JOptionPane.showMessageDialog(StudentSystemFrame.this, "Success: Registration catalog updated safely.");
            }
        });

        // Action listener to capture student target selection updates for specific grades
        studentGradeDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                updateCourseGradeDropdown();
            }
        });

        // Action listener to parse score validation constraints and push updates
        assignGradeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (studentList.isEmpty() || studentGradeDropdown.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "System Error: Missing active student reference value.", "Validation Failure", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String selectedStudent = (String) studentGradeDropdown.getSelectedItem();
                String selectedCourse = (String) courseGradeDropdown.getSelectedItem();
                String gradeInput = gradeField.getText().trim();

                if (selectedCourse == null || selectedCourse.equals("No Enrolled Courses")) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Selection Error: Target student has no active registrations to grade.", "Input Context Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (gradeInput.isEmpty()) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Validation Failure: Score numeric evaluation metric cannot be omitted.", "Input Blank", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Numerical try parsing algorithm safeguarding decimal conversion constraints
                try {
                    double numericalScore = Double.parseDouble(gradeInput);
                    if (numericalScore < 0.0 || numericalScore > 100.0) {
                        JOptionPane.showMessageDialog(StudentSystemFrame.this, "Range Error: Grade entry parameter values must strictly stay between 0 and 100.", "Invalid Value", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException exception) {
                    JOptionPane.showMessageDialog(StudentSystemFrame.this, "Type Error: Input text must stand as a valid decimal number sequence format.", "Format Failure", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String studentId = selectedStudent.split(" - ")[0];

                // Perform dynamic update loop locating internal mapping strings
                for (int i = 0; i < enrollmentRecords.size(); i++) {
                    String currentRecord = enrollmentRecords.get(i);
                    if (currentRecord.startsWith(studentId + ":" + selectedCourse + ":")) {
                        enrollmentRecords.set(i, studentId + ":" + selectedCourse + ":" + gradeInput);
                        break;
                    }
                }

                refreshTableDisplay();
                gradeField.setText("");
                JOptionPane.showMessageDialog(StudentSystemFrame.this, "Success: Master tracking record score modified.");
            }
        });

        // Application manual interface global refresh call
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                refreshTableDisplay();
                updateAllDropdowns();
                JOptionPane.showMessageDialog(StudentSystemFrame.this, "System Update: Views synchronized with memory arrays.");
            }
        });
    }

    // Dynamic interface manipulation component synchronization method
    private void updateAllDropdowns() {
        // Clear all combo contents to prevent stale tracking indices references
        studentUpdateComboBox.removeAllItems();
        studentEnrollDropdown.removeAllItems();
        studentGradeDropdown.removeAllItems();

        if (studentList.isEmpty()) {
            studentUpdateComboBox.addItem("No Students");
            studentEnrollDropdown.addItem("No Eligible Students");
            studentGradeDropdown.addItem("No Students");
        } else {
            for (String studentEntry : studentList) {
                studentUpdateComboBox.addItem(studentEntry);
                studentEnrollDropdown.addItem(studentEntry);
                studentGradeDropdown.addItem(studentEntry);
            }
        }
        updateCourseGradeDropdown();
    }

    // Contextual drop box content processing handler dependent on specific student selection values
    private void updateCourseGradeDropdown() {
        courseGradeDropdown.removeAllItems();
        
        String selectedStudent = (String) studentGradeDropdown.getSelectedItem();
        if (selectedStudent == null || selectedStudent.equals("No Students")) {
            courseGradeDropdown.addItem("No Enrolled Courses");
            return;
        }

        String studentId = selectedStudent.split(" - ")[0];
        int matchingCourseCount = 0;

        for (String record : enrollmentRecords) {
            String[] splitTokens = record.split(":");
            if (splitTokens[0].equals(studentId)) {
                courseGradeDropdown.addItem(splitTokens[1]);
                matchingCourseCount++;
            }
        }

        if (matchingCourseCount == 0) {
            courseGradeDropdown.addItem("No Enrolled Courses");
        }
    }

    // Dynamic relational matrix reconstruction algorithm clearing display table contents
    private void refreshTableDisplay() {
        tableModel.setRowCount(0); // Wipe visual layout elements completely

        // Build grid view rows dynamically via string tokenizer loops
        for (String record : enrollmentRecords) {
            String[] splitTokens = record.split(":");
            String studentId = splitTokens[0];
            String courseName = splitTokens[1];
            String currentGrade = splitTokens[2];

            String studentName = "Unknown Record";
            for (String studentEntry : studentList) {
                String[] innerTokens = studentEntry.split(" - ");
                if (innerTokens[0].equals(studentId)) {
                    studentName = innerTokens[1];
                    break;
                }
            }

            Object[] unifiedRowData = {studentId, studentName, courseName, currentGrade};
            tableModel.addRow(unifiedRowData);
        }

        // Handle solitary display elements when no registrations exist
        if (enrollmentRecords.isEmpty()) {
            for (String studentEntry : studentList) {
                String[] innerTokens = studentEntry.split(" - ");
                Object[] baseRowData = {innerTokens[0], innerTokens[1], "Not Registered", "None Listed"};
                tableModel.addRow(baseRowData);
            }
        }
    }

    public static void main(String[] args) {
        // Safe operational thread deployment sequence launch
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                StudentSystemFrame applicationWindow = new StudentSystemFrame();
                applicationWindow.setVisible(true);
            }
        });
    }
}