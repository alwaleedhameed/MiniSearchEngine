public class SearchResult implements Comparable<SearchResult> {
    private Document doc;
    private double score;

    public SearchResult(Document doc, double score) {
        this.doc = doc;
        this.score = score;
    }

    public Document getDocument() {
        return doc;
    }

    public double getScore() {
        return score;
    }

    @Override
    public int compareTo(SearchResult other) {
        return Double.compare(other.score, this.score);
    }
}