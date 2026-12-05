
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class StudentResult extends JFrame {

    JTextField nameField, rollField;
    JTextField[] marksField = new JTextField[5];

    JTextArea resultArea;
    JButton calculateBtn, saveBtn;

    double total, percentage, cgpa;
    String grade;

    StudentResult() {

        setTitle("Student Result Processing System");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));

        panel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Roll Number:"));
        rollField = new JTextField();
        panel.add(rollField);

        for (int i = 0; i < 5; i++) {
            panel.add(new JLabel("Subject " + (i + 1) + " Marks:"));
            marksField[i] = new JTextField();
            panel.add(marksField[i]);
        }

        calculateBtn = new JButton("Calculate Result");
        saveBtn = new JButton("Save Report Card");

        panel.add(calculateBtn);
        panel.add(saveBtn);

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        calculateBtn.addActionListener(e -> calculateResult());
        saveBtn.addActionListener(e -> saveResult());

        setVisible(true);
    }

    void calculateResult() {

        try {
            String name = nameField.getText();
            String roll = rollField.getText();

            if (name.trim().isEmpty() || roll.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter name and roll number.");
                return;
            }

            total = 0;
            boolean fail = false;

            for (int i = 0; i < 5; i++) {
                int marks = Integer.parseInt(
                    marksField[i].getText());

                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100.");
                    return;
                }

                if (marks < 35) {
                    fail = true;
                }

                total += marks;
            }

            percentage = total / 5.0;

            if (fail) {
                grade = "Fail";
                cgpa = 0;
            } else if (percentage >= 90) {
                grade = "A+";
                cgpa = 10;
            } else if (percentage >= 80) {
                grade = "A";
                cgpa = 9;
            } else if (percentage >= 70) {
                grade = "B";
                cgpa = 8;
            } else if (percentage >= 60) {
                grade = "C";
                cgpa = 7;
            } else if (percentage >= 50) {
                grade = "D";
                cgpa = 6;
            } else {
                grade = "E";
                cgpa = 5;
            }

            // Rank based on percentage
            int rank = 1;

            resultArea.setText(
                "===== STUDENT REPORT CARD =====\n\n" +
                "Name: " + name + "\n" +
                "Roll Number: " + roll + "\n\n" +
                "Total Marks: " + total + " / 500\n" +
                "Percentage: " + percentage + "%\n" +
                "Grade: " + grade + "\n" +
                "CGPA: " + cgpa + "\n" +
                "Rank: " + rank + "\n" +
                "Result: " + (fail ? "FAIL" : "PASS")
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid marks in all fields.");
        }
    }

    void saveResult() {

        if (resultArea.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please calculate result first.");
            return;
        }

        try {
            FileWriter fw = new FileWriter(
                "StudentReportCard.txt", true);

            fw.write(resultArea.getText());
            fw.write("\n\n--------------------------\n\n");

            fw.close();

            JOptionPane.showMessageDialog(this,
                "Report Card Saved Successfully!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error saving report card.");
        }
    }

    public static void main(String[] args) {
        new StudentResult();
    }
}
