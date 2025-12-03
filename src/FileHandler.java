import java.nio.file.*;
import java.io.IOException;

public class FileHandler {

    public static String readFile(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    public static void writeFile(String filePath, String content) throws IOException {
        Files.write(Paths.get(filePath), content.getBytes());
    }

    public static boolean isFileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }
}
