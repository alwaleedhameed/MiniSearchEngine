import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class SearchEngine {
    private InvertedIndex index;
    private Corpus corpus;

    public SearchEngine(Corpus corpus) {
        this.corpus = corpus;
        this.index = new InvertedIndex();
        for (Document doc: corpus.getDocuments()) {
            try {
                List<String> tokens = Tokenizer.tokenize(doc.loadContent());
                index.addDocument(doc, tokens);
            } catch (IOException E) {
                System.out.println("Error getting context from " + doc.getFileName() +  "for corp!!");
            }
        }
    }

    public int getTermCount() {
        return index.getIndex().size();
    }

    public List<SearchResult> search(String query) {
        List<String> terms = QueryParser.parse(query);
        List<SearchResult> results = new ArrayList<>();

        for (Document doc : corpus.getDocuments()) {
            double score = 0;
            boolean matchesAll = true;

            for (String term : terms) {
                HashMap<Document, Integer> docMap = index.getIndex().get(term);
                if (docMap == null || !docMap.containsKey(doc)) {
                    matchesAll = false; // To enforce and operation for muliworded queries
                    break;
                }
                score += docMap.get(doc);
            }
            if (matchesAll) {
                results.add(new SearchResult(doc, score));
            }
        }
        Collections.sort(results);
        return results;
    }
}