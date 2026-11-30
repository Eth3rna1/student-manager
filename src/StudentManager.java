import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class StudentManager {

    private final Map<String, Student> students = new HashMap<>();
    private final FileHandler handler;
    private int nextId = 1;

    public StudentManager(String filePath) {
        this.handler = new FileHandler(filePath);
        loadStudents();
    }

    // Removes characters that would break the file format
    private String clean(String input) {
        return input.replace("\t", " ")
                    .replace("\n", " ")
                    .replace("\r", " ")
                    .trim();
    }

    // Creates and adds a new student
    public Student addStudent(String firstName, String lastName,
                              int age, String course) {

        firstName = clean(firstName);
        lastName = clean(lastName);
        course = clean(course);

        if (firstName.isEmpty() || lastName.isEmpty()) {
            throw new IllegalArgumentException("Names cannot be empty.");
        }

        if (age < 0 || age > 150) {
            throw new IllegalArgumentException(
                "Age must be between 0 and 150."
            );
        }

        Student student = new Student(
            "id" + nextId,
            firstName,
            lastName,
            age,
            course
        );

        if (!addStudent(student)) {
            throw new IllegalStateException(
                "A student with that ID already exists."
            );
        }

        saveStudents();

        return student;
    }

    // Inserts an existing student into the map
    private boolean addStudent(Student student) {
        if (students.containsKey(student.getStudentId())) {
            return false;
        }

        students.put(student.getStudentId(), student);

        // Updates nextId past the highest known ID
        try {
            String id = student.getStudentId();

            if (id.startsWith("id")) {
                int n = Integer.parseInt(id.substring(2));
                nextId = Math.max(nextId, n + 1);
            }
        } catch (NumberFormatException ignored) {
            // ID is not in the expected format
        }

        return true;
    }

    // Returns the student matching the given ID
    public Student getStudent(String studentId) {
        if (!students.containsKey(studentId)) {
            throw new StudentNotFoundException(
                "Could not find student: " + studentId
            );
        }

        return students.get(studentId);
    }

    // Returns all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // Removes a student and saves the updated collection
    public boolean deleteStudent(String studentId) {
        if (students.remove(studentId) == null) {
            return false;
        }

        saveStudents();

        return true;
    }

    // Sorts students according to the provided key
    public <T extends Comparable<? super T>> List<Student> sortStudents(
            Function<Student, T> key) {

        List<Student> sorted = getAllStudents();

        sorted.sort(Comparator.comparing(key));

        return sorted;
    }

    // Sorts students by their ID
    public List<Student> sortedStudents() {
        return sortStudents(Student::getStudentId);
    }

    // Returns a human-readable representation of all students
    public String stringifyStudents() {
        StringBuilder buffer = new StringBuilder();

        for (Student student : sortedStudents()) {
            buffer.append(student.studentDetailsString());
        }

        return buffer.toString();
    }

    // Returns a machine-readable representation of all students
    public String serializeStudents() {
        StringBuilder buffer = new StringBuilder();

        for (Student student : sortedStudents()) {
            buffer.append(student.toFileLine())
                  .append(System.lineSeparator());
        }

        return buffer.toString();
    }

    // Loads students from the file
    private void loadStudents() {
        for (String line : handler.readLines()) {
            if (line.isBlank()) {
                continue;
            }

            Student student = Student.fromFileLine(line);

            if (student == null) {
                System.err.println("Skipping malformed line: " + line);
                continue;
            }

            addStudent(student);
        }
    }

    // Saves students to the file
    public void saveStudents() {
        handler.write(serializeStudents());
    }

    public int size() {
        return students.size();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
