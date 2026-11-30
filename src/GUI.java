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
        add(createButtonPanel(), BorderLayout.SOUTH);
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
        refreshButton.addActionListener(event -> refreshTable());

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

            manager.addStudent(firstName, lastName, age, course);

            refreshTable();
            clearFields();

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
        } else {
            showError("Student could not be found.");
        }
    }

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

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
