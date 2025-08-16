import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
    public String getName() { return name; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
}

public class StudentGradeManagerPro extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel avgLabel, highLabel, lowLabel;

    public StudentGradeManagerPro() {
        setTitle("Student Grade Manager - Advanced");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"Name", "Grade"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

       
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        JButton statsBtn = new JButton("Show Statistics");
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(statsBtn);
        add(buttonPanel, BorderLayout.NORTH);

       
        JPanel statsPanel = new JPanel(new GridLayout(3, 1));
        avgLabel = new JLabel("Average: -");
        highLabel = new JLabel("Highest: -");
        lowLabel = new JLabel("Lowest: -");
        statsPanel.add(avgLabel);
        statsPanel.add(highLabel);
        statsPanel.add(lowLabel);
        add(statsPanel, BorderLayout.SOUTH);

       
        addBtn.addActionListener(e -> addStudent());
        editBtn.addActionListener(e -> editStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        statsBtn.addActionListener(e -> updateStatistics());
    }

    private void addStudent() {
        String name = JOptionPane.showInputDialog(this, "Enter Student Name:");
        if (name == null || name.trim().isEmpty()) return;

      
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                JOptionPane.showMessageDialog(this, "Student already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        try {
            String gradeStr = JOptionPane.showInputDialog(this, "Enter " + name + "'s Grade:");
            if (gradeStr == null) return;
            double grade = Double.parseDouble(gradeStr);

            Student student = new Student(name, grade);
            students.add(student);
            tableModel.addRow(new Object[]{name, grade});
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid grade!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = students.get(row);
        try {
            String gradeStr = JOptionPane.showInputDialog(this, "Enter new grade for " + student.getName() + ":", student.getGrade());
            if (gradeStr == null) return;
            double grade = Double.parseDouble(gradeStr);

            student.setGrade(grade);
            tableModel.setValueAt(grade, row, 1);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid grade!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        students.remove(row);
        tableModel.removeRow(row);
    }

    private void updateStatistics() {
        if (students.isEmpty()) {
            avgLabel.setText("Average: -");
            highLabel.setText("Highest: -");
            lowLabel.setText("Lowest: -");
            return;
        }

        double total = 0, highest = Double.NEGATIVE_INFINITY, lowest = Double.POSITIVE_INFINITY;
        String topStudent = "", lowStudent = "";

        for (Student s : students) {
            double g = s.getGrade();
            total += g;
            if (g > highest) { highest = g; topStudent = s.getName(); }
            if (g < lowest) { lowest = g; lowStudent = s.getName(); }
        }

        double avg = total / students.size();
        avgLabel.setText(String.format("Average: %.2f", avg));
        highLabel.setText("Highest: " + highest + " (" + topStudent + ")");
        lowLabel.setText("Lowest: " + lowest + " (" + lowStudent + ")");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGradeManagerPro app = new StudentGradeManagerPro();
            app.setVisible(true);
        });
    }
}