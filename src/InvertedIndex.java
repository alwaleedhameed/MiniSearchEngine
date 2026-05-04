import java.util.HashMap;
import java.util.List;

public class InvertedIndex {
    private HashMap<String, HashMap<Document, Integer>> index;

    public InvertedIndex() {
        index = new HashMap<>();
    }

    public void addDocument(Document doc, List<String> tokens) {
        for (String token : tokens) {
            index.putIfAbsent(token, new HashMap<>());
            HashMap<Document, Integer> docMap = index.get(token);
            docMap.put(doc, docMap.getOrDefault(doc, 0) +1);
        }
    }

    public HashMap<String, HashMap<Document, Integer>> getIndex() {
        return index;
    }
}