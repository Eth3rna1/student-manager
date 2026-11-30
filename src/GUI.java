import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GUI extends JFrame {

    private final StudentManager manager;

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField ageField;
    private JTextField courseField;

    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public GUI(StudentManager manager) {
        super("Student Management System");

        this.manager = manager;

        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
        refreshTable();
    }

    private void initializeComponents() {
        add(createInputPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(createButtonPanel(), BorderLayout.CENTER);
        bottomPanel.add(createStatusBar(), BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createStatusBar() {
        JPanel panel = new JPanel(new BorderLayout());

        statusLabel = new JLabel("Ready");
        statusLabel.setForeground(Color.GRAY);

        panel.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );

        panel.add(statusLabel, BorderLayout.WEST);

        return panel;
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createTitledBorder("Student Information")
        );

        firstNameField = new JTextField();
        lastNameField = new JTextField();
        ageField = new JTextField();
        courseField = new JTextField();

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        panel.add(new JLabel("Course:"));
        panel.add(courseField);

        return panel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {
            "ID", "First Name", "Last Name", "Age", "Course"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        return new JScrollPane(studentTable);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add Student");
        JButton removeButton = new JButton("Remove Student");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(event -> addStudent());
        removeButton.addActionListener(event -> removeStudent());

        refreshButton.addActionListener(event -> {
            refreshTable();
            showInfo("Student list refreshed.");
        });

        panel.add(addButton);
        panel.add(removeButton);
        panel.add(refreshButton);

        return panel;
    }

    private void addStudent() {
        try {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            int age = Integer.parseInt(ageField.getText().trim());
            String course = courseField.getText();

            Student student = manager.addStudent(
                firstName, lastName, age, course
            );

            refreshTable();
            clearFields();

            showSuccess(
                "Student " + student.getFirstName() + " " +
                student.getLastName() + " added successfully."
            );

        } catch (NumberFormatException e) {
            showError("Age must be a whole number.");

        } catch (IllegalArgumentException | IllegalStateException e) {
            showError(e.getMessage());
        }
    }

    private void removeStudent() {
        int row = studentTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a student.");
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(row);

        String studentId = (String) tableModel.getValueAt(modelRow, 0);

        if (manager.deleteStudent(studentId)) {
            refreshTable();
            showSuccess("Student removed successfully.");
        } else {
            showError("Student could not be found.");
        }
    }

    // Updates the status bar
    private void showStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
    }

    private void showSuccess(String message) {
        showStatus(message, new Color(34, 139, 34));
    }

    private void showError(String message) {
        showStatus(message, Color.RED);
    }

    private void showInfo(String message) {
        showStatus(message, Color.GRAY);
    }

    // Synchronizes the table with the student manager
    private void refreshTable() {
        tableModel.setRowCount(0);

        for (Student student : manager.sortedStudents()) {
            Object[] row = {
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getAge(),
                student.getCourse()
            };

            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        ageField.setText("");
        courseField.setText("");
    }
}
