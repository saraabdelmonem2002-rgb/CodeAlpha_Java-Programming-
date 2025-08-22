package gradetracker;

import javax.swing.*;
import java.awt.*;
public class GradeTrackerFrame extends JFrame {
    private final GradeBook gradeBook = new GradeBook();

    private final JTextField nameField = new JTextField(15);
    private final JTextField gradeField = new JTextField(6);

    private final DefaultListModel<Student> listModel = new DefaultListModel<>();
    private final JList<Student> studentList = new JList<>(listModel);

    private final JTextArea reportArea = new JTextArea(6, 40);

    public GradeTrackerFrame() {
        super("Student Grade Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));


        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.add(new JLabel("Student Name:"));
        top.add(nameField);
        top.add(new JLabel("Grade:"));
        top.add(gradeField);

        JButton addBtn = new JButton("Add");
        JButton removeBtn = new JButton("Remove Selected");
        JButton reportBtn = new JButton("Show Report");
        JButton clearBtn = new JButton("Clear All");

        top.add(addBtn);
        top.add(removeBtn);
        top.add(reportBtn);
        top.add(clearBtn);

        add(top, BorderLayout.NORTH);


        studentList.setVisibleRowCount(10);
        add(new JScrollPane(studentList), BorderLayout.CENTER);


        reportArea.setEditable(false);
        add(new JScrollPane(reportArea), BorderLayout.SOUTH);

        addBtn.addActionListener(e -> onAdd());
        removeBtn.addActionListener(e -> onRemove());
        reportBtn.addActionListener(e -> onReport());
        clearBtn.addActionListener(e -> onClear());

        pack();
        setLocationRelativeTo(null); // center on screen
    }

    private void onAdd() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the student's name.",
                    "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double grade;
        try {
            grade = Double.parseDouble(gradeText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Grade must be a number (e.g., 87.5).",
                    "Invalid Grade", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (grade < 0 || grade > 100) {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Grade is outside 0–100. Add anyway?",
                    "Out of Range", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) return;
        }

        Student s = new Student(name, grade);
        gradeBook.add(s);
        listModel.addElement(s);

        nameField.setText("");
        gradeField.setText("");
        nameField.requestFocusInWindow();
    }

    private void onRemove() {
        int idx = studentList.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a student to remove.",
                    "Nothing Selected", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        gradeBook.removeAt(idx);
        listModel.remove(idx);
    }

    private void onReport() {
        if (gradeBook.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students added yet.",
                    "Empty", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Stats st = gradeBook.computeStats();
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Summary Report ---\n");
        sb.append("Students Count : ").append(st.count).append("\n");
        sb.append(String.format("Average       : %.2f%n", st.average));
        sb.append(String.format("Highest       : %.2f (%s)%n", st.highest, st.highestName));
        sb.append(String.format("Lowest        : %.2f (%s)%n", st.lowest, st.lowestName));
        sb.append("----------------------\n");
        reportArea.append(sb.toString());
    }

    private void onClear() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Clear all students?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) return;

        gradeBook.clear();
        listModel.clear();
        reportArea.setText("");
    }
}

