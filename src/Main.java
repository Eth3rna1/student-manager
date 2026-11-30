import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager("./students.txt");
        
        SwingUtilities.invokeLater(() -> {
            GUI gui = new GUI(studentManager);
            gui.setVisible(true);
        });
    }
}

//     public static void main(String[] args) {
//
//         StudentManager manager = new StudentManager("./students.txt");
//         Scanner scanner = new Scanner(System.in);
//
//         System.out.println("Loaded " + manager.size() + " student(s).");
//         System.out.print(manager.stringifyStudents());
//
//         while (true) {
//             System.out.print("add / remove / list / quit: ");
//
//             if (!scanner.hasNextLine()) {
//                 return;
//             }
//
//             String choice = scanner.nextLine().trim().toLowerCase();
//
//             switch (choice) {
//                 case "add":
//                     addStudent(manager, scanner);
//                     break;
//
//                 case "remove":
//                     removeStudent(manager, scanner);
//                     break;
//
//                 case "list":
//                     if (manager.isEmpty()) {
//                         System.out.println("No students yet.");
//                     } else {
//                         System.out.print(manager.stringifyStudents());
//                     }
//                     break;
//
//                 case "quit":
//                     return;
//
//                 default:
//                     System.out.println("Not a valid choice. Try again.");
//             }
//         }
//     }
//
//     private static void addStudent(StudentManager manager, Scanner scanner) {
//
//         try {
//             System.out.print("First Name: ");
//             String firstName = scanner.nextLine();
//
//             System.out.print("Last Name: ");
//             String lastName = scanner.nextLine();
//
//             System.out.print("Age: ");
//             int age = Integer.parseInt(scanner.nextLine().trim());
//
//             System.out.print("Course: ");
//             String course = scanner.nextLine();
//
//             Student student = manager.addStudent(
//                 firstName, lastName, age, course
//             );
//
//             System.out.print("Added: " + student.studentDetailsString());
//
//         } catch (NumberFormatException e) {
//             System.out.println("Age must be a whole number.");
//
//         } catch (IllegalArgumentException | IllegalStateException e) {
//             System.out.println(e.getMessage());
//         }
//     }
//
//     private static void removeStudent(StudentManager manager, Scanner scanner) {
//
//         System.out.print("Student ID: ");
//         String studentId = scanner.nextLine().trim();
//
//         if (manager.deleteStudent(studentId)) {
//             System.out.println("Removed " + studentId + ".");
//         } else {
//             System.out.println("No student with that ID.");
//         }
//     }
// }
