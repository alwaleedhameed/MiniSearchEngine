import java.util.List;

public class QueryParser {
    public static List<String> parse(String query) {
        return Tokenizer.tokenize(query);
    }
}