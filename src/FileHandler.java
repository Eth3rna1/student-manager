import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private final String location;

    public FileHandler(String location) {
        this.location = location;
    }

    // Returns each line of the file
    public List<String> readLines() {
        Path path = Path.of(location);

        if (!Files.exists(path)) {
            return new ArrayList<>();
        }

        try {
            return Files.readAllLines(path);
        } catch (IOException e) {
            System.err.println(
                "Error reading file: " + e.getMessage()
            );

            return new ArrayList<>();
        }
    }

    // Returns the entire contents of the file
    public String read() {
        Path path = Path.of(location);

        if (!Files.exists(path)) {
            return "";
        }

        try {
            return Files.readString(path);
        } catch (IOException e) {
            System.err.println(
                "Error reading file: " + e.getMessage()
            );

            return "";
        }
    }

    // Creates the file if necessary, otherwise overwrites it
    public void write(String content) {
        try {
            Files.writeString(Path.of(location), content);
        } catch (IOException e) {
            System.err.println(
                "Error writing file: " + e.getMessage()
            );
        }
    }
}
