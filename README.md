# CSEN 112L — Mini Search Engine

**Section 1 Only** | Dr. Rafael Papallas (rp00@aubmed.ac.cy)

---

This project asks you to design and implement a mini search engine in Java. The system should read a collection of text documents, preprocess and index them, and allow a user to perform searches over the collection.

The project is intended to consolidate the main topics of the course, including Java programming, object-oriented design, collections, file I/O, strings, exceptions, and algorithmic thinking. It is also designed so that it can later be extended in a practical exam through additional features and implementation tasks.

> **Note:** This project is intended **ONLY for Section 1 students** (second and third year students). First year students are **NOT** expected to submit a solution to this project, and if they do it will not be marked.

**Submission:** Submit a single zip file on Moodle containing the code and a report.
**Deadline:** 4th of May 2026 at 23:59, Cyprus time.

---

## 1. Project Overview

You will build a command-line Java application called `MiniSearchEngine`. The application will:

- Scan a specified folder containing plain-text documents
- Build an internal index of the words appearing in those documents
- Answer user queries by returning matching documents ranked from most to least relevant

Your program should **not** depend on external search libraries. The purpose of the project is for you to implement the core components yourself using Java features and techniques studied in this course.

At a high level, the system should support the following workflow:

1. Read a folder of text files
2. Load and parse each file
3. Tokenize and normalize the text
4. Build an inverted index
5. Accept search queries from the user
6. Return the matching documents in ranked order
7. Handle invalid input and runtime problems gracefully

---

## 2. Learning Goals

By completing this project, you should strengthen your ability to:

- Write medium-sized Java programs with multiple classes
- Design a clean object-oriented architecture
- Use Java collections such as lists, sets, and maps effectively
- Work with strings and text processing
- Read from files and directories
- Design and implement algorithms for indexing and searching
- Handle invalid input and exceptional cases robustly
- Test and document a non-trivial Java application

---

## 3. Functional Requirements

### 3.1 Document Collection

Your program must read a directory containing text files (provided as a command-line argument). Each file is treated as a document in the search collection.

At minimum, the program must:

- Detect all `.txt` files in the chosen folder
- Assign each document a unique identifier
- Store document metadata such as file name and path
- Load document contents into memory when needed

If a file cannot be read, your program should not crash unexpectedly. Instead, it should handle the problem clearly and continue whenever reasonable.

### 3.2 Text Processing

For each document, your program must preprocess the text before indexing it. At minimum, preprocessing should include:

- Converting text to lowercase
- Splitting text into tokens (words)
- Ignoring punctuation where appropriate
- Ignoring empty tokens

### 3.3 Inverted Index

Your system must build an inverted index — for each word, the system should know in which documents that word appears.

For example, if the word `java` appears in documents 1 and 3, the index stores:

```
java -> [document 1, document 3]
```

Or, in a more advanced form:

```
java -> {document 1: frequency, document 3: frequency}
```

Your choice of representation should be justified by your design.

### 3.4 Query Processing

The user must be able to type a query and receive a list of matching documents. At minimum, your program must support:

- Single-word queries, e.g. `java`
- Multi-word queries, e.g. `java inheritance`
- Returning all documents that match at least one query term

You should clearly define how multi-word queries are interpreted. For example:

- **OR queries:** documents containing any of the words
- **AND queries:** documents containing all of the words

Your report must explain the interpretation you implemented.

### 3.5 Ranking

The program must rank results so that more relevant documents appear first. At minimum, ranking may be based on simple term frequency, such as:

- The number of times the query word appears in a document
- The total score across all query terms

### 3.6 User Interface

The project should include a command-line interface. A typical user session might look like:

```
Mini Search Engine
——————————————————
1. Build index
2. Search
3. Show statistics
4. Exit

Enter choice: 2
Enter query: java inheritance

Results:
1. oop_notes.txt           (score: 8)
2. lecture11.txt           (score: 5)
3. practice_questions.txt  (score: 2)
```

The interface should be clear, readable, and robust against invalid input.

---

## 4. Required Object-Oriented Design

Your solution must be structured using multiple classes and follow OOP principles such as inheritance and encapsulation. You are expected to demonstrate good object-oriented design — **do not write everything inside `main`!**

The exact design is up to you, but your program should include classes similar in spirit to the following:

| Class | Responsibility |
|---|---|
| `Document` | Represents a single text document |
| `Corpus` | Represents the collection of documents |
| `Tokenizer` | Handles text preprocessing and token extraction |
| `InvertedIndex` | Stores the mapping from terms to documents |
| `SearchEngine` | Coordinates indexing and searching |
| `QueryParser` | Interprets user queries |
| `SearchResult` | Stores a document and its relevance score |

You may also define interfaces or abstract classes where appropriate. For example, you could define a ranking strategy interface if you want different ranking methods.

Your final design should aim for **high cohesion and low coupling**. The above is just an example.

---

## 5. Technical Requirements

Your implementation must satisfy the following constraints:

- The project must be written in Java
- The program must compile and run from the command line
- The project must be split into multiple source files
- You must use appropriate Java collections
- You must use file I/O to read documents
- You must use exception handling meaningfully
- You must include comments and reasonable documentation
- You must **not** use external search-engine libraries
- Your code should be well formatted and follow Java naming conventions

You may use standard Java libraries.

---

## 6. Exception Handling

Exception handling is an explicit part of this project. Your system should deal properly with situations such as:

- Missing folder path
- Invalid folder path
- Unreadable file
- Empty document collection
- Malformed user input
- Query submitted before index construction

You should not allow the program to terminate with a raw stack trace during normal usage. Catch and handle errors in a controlled, user-friendly way whenever appropriate.

---

## 8. Deliverables

You must submit the following:

1. **Source code** for the complete project (as a zip file)
2. **A short report** (max 5 pages) describing:
   - Your OOP design
   - Your main classes and their responsibilities
   - Your chosen data structures
   - Your ranking method
   - Any limitations or future improvements
3. **A small example document collection** for testing
4. **Clear instructions** on how to compile and run the program (this README)

---

## 9. Assessment Criteria

Your project will be assessed on:

- Correctness of indexing and searching
- Quality of object-oriented design
- Proper use of Java collections and file I/O
- Quality of exception handling
- Readability, structure, and documentation of the code
- Correctness and clarity of the report
- Overall robustness and completeness

**Marking breakdown:**

| Criterion | Weight |
|---|---|
| Program correctness | 20% |
| Report and documentation | 10% |
| OOP design and code structure | 10% |
| Data structures and algorithms | 10% |
| Exception handling and robustness | 5% |
| Code quality and style | 5% |

The project weights **60% of your course grade**.

---

## 11. Exam Expansion

One purpose of this project is to serve as a strong foundation for a later practical final exam. In such an exam, you may be asked to extend your existing code with a new feature under time constraints.

For this reason, your architecture should be **modular and extensible**. Avoid writing a monolithic solution.

---

## 12. Academic Integrity

You may discuss high-level ideas with classmates, but the submitted implementation must be your own work. You are responsible for understanding and explaining every part of your code.

AI tools are permitted; their use must comply with university policy and any permitted use must be acknowledged appropriately. Note that during the final exam, AI tools will not be available and you will have to build on your submitted code — ensure you understand everything you submit.

---

## 13. Final Remarks

A strong solution is not just one that works on a few inputs. A strong solution is one that is **well structured, easy to extend, robust against errors, and clearly designed**.

Think carefully about how your classes interact, how your data is stored, and how future features could be added with minimal rewriting. Your goal is to build a small but well-engineered software system.
