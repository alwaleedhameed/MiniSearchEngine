import java.util.*;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Provide a folder path when running!!");
            return;
        }

        Corpus corpus = new Corpus(args[0]);
        if (corpus.getDocuments().isEmpty()) {
            System.out.println("No documents in the folder </3");
            return;
        }

        SearchEngine engine = new SearchEngine(corpus);
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\nMini Search Engine\n------------------\n1. Build index\n2. Search\n3. Show statistics\n4. Exit\n\nChoice: ");

            String input = sc.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.println("\nBuilding index...:\n Index Built! Document count = " + corpus.size()); // Already initialized but just for CLI interface complimenting
                    break;
                case "2":
                    System.out.print("\nEnter query: ");
                    String query = sc.nextLine().trim();
                    if (query.isEmpty()) {
                        System.out.println("Query cannot be empty.");
                        break;
                    }
                    List<SearchResult> results = engine.search(query);
                    if (results.isEmpty()) {
                        System.out.println("No results found.");
                    } else {
                        double total = results.stream().mapToDouble(SearchResult::getScore).sum(); // some tough methods I learned from AI
                        for (SearchResult r : results) { // My scoring is with probabilities where higher means more likely to be the most relevant document 
                            double pctge = (r.getScore() / total) * 100;
                            System.out.println("  " + r.getDocument().getFileName() + " - " + Math.round(pctge) + "%");
                        }
                    }
                    break;
                case "3":
                    System.out.println("Documents: " + corpus.size());
                    System.out.println("Unique terms: " + engine.getTermCount());
                    break;
                case "4":
                    System.out.println("\nThanks for using my mini search engine B-)");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
