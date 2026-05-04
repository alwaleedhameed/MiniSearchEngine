import java.io.*;
import java.nio.file.*;

public class Document {
    private Path path;
    private int id;

    public Document(Path path, int id) {
        this.path = path;
        this.id = id;
    }

    public String getFileName() {
        return path.getFileName().toString();
    }

    public int getId() {
        return id;
    }

    public String loadContent() throws IOException {
        return Files.readString(path);
    }
}