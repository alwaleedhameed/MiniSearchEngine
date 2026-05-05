# CSEN112L Mini Search Engine
**Done by Alwalid Hemaid**

---

### CONTEXT:

This was an academic assignment that accounted for 60% of my course that demonstrates my understanding of basic Java OOP principles, graph theory, text preprocessing, tokenization, and data structures that were taught in the course.

---

## 1. Introduction

This report describes the design and implementation of the end-of-term project for our java course that involved creating our own mini search engine. The system reads a folder of documents, preprocesses and indexes their content, and allows a user to perform ranked searches through a simple CLI-like menu interface. The goal was to implement the core components of a search engine from scratch, with search functions being a little similar to general web ones with the usage of the AND requirement when dealing with multi-query requests, all with usign the OOP principles we took over the lats two courses related to the matter.

---

## 2. OOP Design

The system is structured around a clear pipeline: load -> tokenize -> index -> query -> rank -> display, which is proven by the classes noted for the project. Each stage is handled by a dedicated class, keeping responsibilities isolated and the overall design modular. The design follows two core OOP principles throughout:

- **High cohesion:** each class has one well-defined job and does not reach into the concerns of others.
- **Low coupling:** classes communicate through method calls and return values, not by directly accessing each other's internal state.

This made the system straightforward to build incrementally and easy to reason about and it means new features (a different ranking strategy, a new query mode, a GUI front-end) could be bolted on without rewriting existing classes.

---

## 3. Classes and Responsibilities

### Document
Wraps a single .txt file. Stores the file's Path and a unique integer ID assigned by the Corpus. Exposes the filename via getFileName(), the ID via getId(), and loads the file's raw text content via loadContent(), which throws IOException so callers handle file errors explicitly. The class deliberately holds no parsed or tokenized content that is the Tokenizer's job.

### Corpus
Receives a folder path as a String, converts it to a Path, and uses Files.list() to scan the directory. It filters for .txt files only, wraps each in a Document with an incrementing ID, and stores them in an ArrayList\<Document\>. Exposes the full list via getDocuments() and the count via size(). If the folder cannot be read, it catches the IOException and prints a user-friendly message rather than crashing.

### Tokenizer
A stateless utility class with a single static method tokenize(String text). It lowercases the input, strips all non-alphanumeric characters using a regex, splits on whitespace, and removes any empty strings that splitting may produce. Being static means it never needs to be instantiated. Both documents and queries pass through the same method, guaranteeing consistent normalization.

### InvertedIndex
The core data structure of the system. Stores a:

```
HashMap<String, HashMap<Document, Integer>>
```

A map from each term to a nested map of documents and their term frequencies. The addDocument() method iterates through the token list and uses putIfAbsent and getOrDefault to build frequencies efficiently. Exposes the full map via getIndex().

### QueryParser
A thin class whose only job is to take a raw query string from the user and return a clean List\<String\> of terms by delegating to Tokenizer.tokenize(). It exists to decouple the CLI layer from any knowledge of tokenization.

### SearchResult
Pairs a Document with a double relevance score. Implements Comparable\<SearchResult\> with a compareTo method that orders results in descending score order (higher score first), enabling Collections.sort() to rank results correctly.

### SearchEngine
The orchestrator. Its constructor receives a Corpus, initializes an InvertedIndex, and immediately indexes every document to load content, tokenize it, feed tokens into the index. Its search(String query) method parses the query into terms, evaluates every document, computes a score, sorts the results, and returns them.

### Main
The entry point and CLI. Reads the folder path from args[0], builds the Corpus and SearchEngine, then runs a while loop presenting a four-option menu. Uses a Scanner for user input and a switch statement to delegate to the appropriate logic. Handles edge cases with clear printed messages.

---

## 4. Data Structures

The central data structure is the inverted index, represented as:

```
HashMap<String, HashMap<Document, Integer>>
```

The outer HashMap maps each unique term to an inner HashMap. The inner HashMap maps each Document that contains the term to the number of times that term appears in it.

This structure was chosen for three reasons:
- O(1) average-case lookup given a query term, regardless of corpus size.
- Frequency storage as it avoids re-scanning documents every time.
- Natural fit for AND queries like realistic internet models (checking whether a document appears in every term's inner map is straightforward).

Documents are stored in an ArrayList\<Document\> in Corpus because order is preserved and only iteration is needed. Results are stored in an ArrayList\<SearchResult\> and sorted in-place using Collections.sort(), using the natural ordering defined by SearchResult.compareTo() method.

---

## 5. Ranking Method

Ranking is based on term frequency (TF) scoring with percentage normalization.

For a given query, the system first filters documents using AND semantics, a document is only considered a match if it contains every query term. For each matching document, the score is computed as:

```
score(doc) = Σ frequency(term, doc)   for each term in query
```

For display, scores are normalized to percentages relative to the total score across all results:

```
percentage(doc) = score(doc) / Σ score(all results) × 100
```

This means a document that accounts for 70% of the total term frequency across all results is displayed as 70%, giving the user an intuitive sense of relative relevance rather than raw numbers.

---

## 6. Exception Handling

The spec explicitly required no raw stack traces during normal usage. Exception handling was applied at four boundaries:

- **Missing folder argument (Main):** checks args.length == 0 before anything else and exits with a clear message.
- **Unreadable folder (Corpus):** wraps Files.list() in a try/catch IOException and prints a friendly error.
- **Unreadable individual file (SearchEngine constructor):** wraps doc.loadContent() in a try/catch so one bad file does not abort indexing of the rest.
- **Empty query (Main):** checks for an empty string before calling search() and prompts the user to try again.

---

## 7. Demo Run

```
alwaleed@ALWaleedsVivobook:~/projects/AUBM/MiniSearchEngine$ java -cp src Main docs

Mini Search Engine
------------------
1. Build index
2. Search
3. Show statistics
4. Exit

Choice: 1

Building index...:
 Index Built! Corpus size = 5

Mini Search Engine
------------------
1. Build index
2. Search
3. Show statistics
4. Exit

Choice: 2

Enter query: java
  java.txt - 100%

Mini Search Engine
------------------
1. Build index
2. Search
3. Show statistics
4. Exit

Choice: 2

Enter query: the
  search_engines.txt - 60%
  algorithms.txt - 20%
  databases.txt - 20%

Mini Search Engine
------------------
1. Build index
2. Search
3. Show statistics
4. Exit

Choice: 3
Documents: 5
Unique terms: 113

Mini Search Engine
------------------
1. Build index
2. Search
3. Show statistics
4. Exit

Choice: 4

Thanks for using my mini search engine B-)
alwaleed@ALWaleedsVivobook:~/projects/AUBM/MiniSearchEngine$
```

---

## 8. Limitations and Future Improvements

- **Stopword filtering:** common words like "the", "is", and "a" are currently indexed. Adding a stopword list would reduce index size and improve result quality.
- **OR query support:** currently multi-word queries use strict AND logic. Supporting OR or phrase queries would increase recall.

---

## 9. Conclusion

The Mini Search Engine meets all functional and structural requirements. It correctly loads and indexes a document collection, processes multi-word queries with AND logic, ranks results by term frequency, and handles error conditions gracefully throughout. The modular class design means each component can be understood, tested, or extended in isolation; a property that will matter when the codebase is extended under exam conditions.