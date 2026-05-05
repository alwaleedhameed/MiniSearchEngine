import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Corpus {
    private List<Document> docs;

    public Corpus(String folderPath){
        docs = new ArrayList<>();
        Path folder = Path.of(folderPath);
        try {
            int id = 0;
            List<Path> files = Files.list(folder).toList();
            for (Path file : files) {
                if (file.toString().endsWith(".txt")) {
                    docs.add(new Document(file, id));
                    id++;
                }
            }
        } catch (IOException e) {
            System.out.println("Couldn't find the folder!!!");
        }
    }

    public List<Document> getDocuments() {
        return docs;
    }

    public int size() {
        return docs.size();
    }
}