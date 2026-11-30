public class Student {

    private final String studentId;
    private String firstName;
    private String lastName;
    private int age;
    private String course;

    public Student(String studentId, String firstName,
                   String lastName, int age, String course) {

        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.course = course;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void updateAge(int newAge) {
        this.age = newAge;
    }

    public void updateCourse(String newCourse) {
        this.course = newCourse;
    }

    // Returns a human-readable representation
    public String studentDetailsString() {
        return String.format(
            "Student ID: %s | Name: %s | Last Name: %s | Age: %d | Course: %s%n",
            studentId, firstName, lastName, age, course
        );
    }

    // Serializes the student into a tab-separated string
    public String toFileLine() {
        return String.join(
            "\t",
            studentId,
            firstName,
            lastName,
            Integer.toString(age),
            course
        );
    }

    // Deserializes a student from a tab-separated string
    public static Student fromFileLine(String line) {
        String[] parts = line.split("\t", -1);

        if (parts.length != 5) {
            return null;
        }

        try {
            return new Student(
                parts[0],
                parts[1],
                parts[2],
                Integer.parseInt(parts[3]),
                parts[4]
            );
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
