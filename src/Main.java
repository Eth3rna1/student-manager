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
