import java.util.*;

public class Tokenizer {
    public static List<String> tokenize(String text) {
        text = text.toLowerCase();
        text = text.replaceAll("[^a-z0-9 ]", "");
        String[] parts = text.split("\\s+"); // (any whitespace like tabs, multiple spaces, newlines)
        
        List<String> tokens = new ArrayList<>(Arrays.asList(parts));
        tokens.removeIf(t -> t.isEmpty());

        return tokens;
    }
}