import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker extends JFrame implements ActionListener {

    JLabel titleLabel, nameLabel, marksLabel, avgLabel, highLabel, lowLabel;

    JTextField nameField, marksField;

    JButton addButton, clearButton, exitButton,deleteButton;;

    JTable table;
    DefaultTableModel model;

    ArrayList<Student> studentList = new ArrayList<>();

    StudentGradeTracker() {

        // Frame
        setTitle("Student Grade Tracker");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background
        getContentPane().setBackground(new Color(20, 20, 20));

        // Title
        titleLabel = new JLabel("STUDENT GRADE TRACKER SYSTEM");
        titleLabel.setBounds(180, 20, 500, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        // Name Label
        nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(80, 100, 150, 30);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nameLabel.setForeground(Color.WHITE);
        add(nameLabel);

        // Name Field
        nameField = new JTextField();
        nameField.setBounds(250, 100, 200, 30);
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(nameField);

        // Marks Label
        marksLabel = new JLabel("Student Marks:");
        marksLabel.setBounds(80, 160, 150, 30);
        marksLabel.setFont(new Font("Arial", Font.BOLD, 18));
        marksLabel.setForeground(Color.WHITE);
        add(marksLabel);

        // Marks Field
        marksField = new JTextField();
        marksField.setBounds(250, 160, 200, 30);
        marksField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(marksField);

        // Add Button
        addButton = new JButton("Add Student");
        addButton.setBounds(80, 230, 170, 40);
        addButton.setBackground(new Color(0, 120, 215));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.addActionListener(this);
        add(addButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setBounds(280, 230, 120, 40);
        clearButton.setBackground(Color.GRAY);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Arial", Font.BOLD, 16));
        clearButton.addActionListener(this);
        add(clearButton);

        // Exit Button
        exitButton = new JButton("Exit");
        exitButton.setBounds(430, 230, 120, 40);
        exitButton.setBackground(Color.RED);
        exitButton.setForeground(Color.WHITE);
        exitButton.setFont(new Font("Arial", Font.BOLD, 16));
        exitButton.addActionListener(this);
        add(exitButton);
        
        //delete particular data from table
        deleteButton = new JButton("Delete");
        deleteButton.setBounds(580, 230, 120, 40);
        deleteButton.setBackground(new Color(255, 140, 0));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 16));
        deleteButton.addActionListener(this);
        add(deleteButton);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Student Name");
        model.addColumn("Marks");
        model.addColumn("Grade");

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(25);

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(80, 320, 600, 150);
        add(pane);

        // Average Label
        avgLabel = new JLabel("Average Marks: ");
        avgLabel.setBounds(80, 500, 250, 30);
        avgLabel.setFont(new Font("Arial", Font.BOLD, 18));
        avgLabel.setForeground(Color.WHITE);
        add(avgLabel);

        // Highest Label
        highLabel = new JLabel("Highest Marks: ");
        highLabel.setBounds(320, 500, 250, 30);
        highLabel.setFont(new Font("Arial", Font.BOLD, 18));
        highLabel.setForeground(Color.WHITE);
        add(highLabel);

        // Lowest Label
        lowLabel = new JLabel("Lowest Marks: ");
        lowLabel.setBounds(560, 500, 250, 30);
        lowLabel.setFont(new Font("Arial", Font.BOLD, 18));
        lowLabel.setForeground(Color.WHITE);
        add(lowLabel);

        setVisible(true);
    }

    // Grade Method
    String calculateGrade(int marks) {

        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 50)
            return "C";
        else
            return "Fail";
    }

    // Update Report
    void updateReport() {

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (Student s : studentList) {

            total += s.marks;

            if (s.marks > highest)
                highest = s.marks;

            if (s.marks < lowest)
                lowest = s.marks;
        }

        double average = (double) total / studentList.size();

        avgLabel.setText(
                "Average Marks: " +
                        String.format("%.2f", average));
        highLabel.setText("Highest Marks: " + highest);
        lowLabel.setText("Lowest Marks: " + lowest);
    }
    // Delete Selected Row Function
void deleteStudent() {

    int selectedRow = table.getSelectedRow();

    if (selectedRow != -1) {

        // Remove from ArrayList
        studentList.remove(selectedRow);

        // Remove from Table
        model.removeRow(selectedRow);

        // Update Report
        if (studentList.size() > 0) {

            updateReport();

        } else {

            avgLabel.setText("Average Marks: ");
            highLabel.setText("Highest Marks: ");
            lowLabel.setText("Lowest Marks: ");
        }

        JOptionPane.showMessageDialog(this,
                "Student Record Deleted");

    } else {

        JOptionPane.showMessageDialog(this,
                "Please Select Row To Delete");
    }
}

    public void actionPerformed(ActionEvent e) {

        // Add Student
        if (e.getSource() == addButton) {

            String name = nameField.getText();
            String marksText = marksField.getText();

            if (name.isEmpty() || marksText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please Fill All Fields");

                return;
            }

            int marks;

            try {

                marks = Integer.parseInt(marksText);

                if (marks < 0 || marks > 100) {

                    JOptionPane.showMessageDialog(this,
                            "Marks Must Be Between 0 to 100");

                    return;
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid Marks");

                return;
            }

            Student s = new Student(name, marks);

            studentList.add(s);

            model.addRow(new Object[] {
                    name,
                    marks,
                    calculateGrade(marks)
            });

            updateReport();

            nameField.setText("");
            marksField.setText("");
        }

        // Clear
        if (e.getSource() == clearButton) {

            nameField.setText("");
            marksField.setText("");
        }

        // Exit
        if (e.getSource() == exitButton) {

            System.exit(0);
        }
        //delete particular data from table
        if (e.getSource() == deleteButton) {
            deleteStudent();
        }
    }

    public static void main(String[] args) {

        new StudentGradeTracker();
    }
}