Inverted Index Search Engine
This project is a lightweight search engine built around an inverted index. It processes a collection of documents, constructs an index that maps terms to the documents that contain them, and supports efficient ranked retrieval for user queries. The goal is to demonstrate how fundamental search systems work internally, from text preprocessing to scoring and ranking.
Features
Inverted Index
Implements a standard inverted index that records, for each term, the list of documents in which it appears along with term frequencies and (optionally) token positions. This structure enables fast term lookup and efficient multi-term queries.
Document Processing
Includes a basic text-processing pipeline for tokenization, case folding, stop-word removal, and optional stemming or lemmatization. These steps normalize documents before indexing.
Query Engine
Supports single-term and multi-term queries, Boolean AND / OR logic, and ranked retrieval using TF-IDF or another scoring model. If positional data is stored, the engine can also perform phrase queries.
Storage Model
Uses dictionaries or hash maps for term-to-postings mapping and dynamic posting lists for document IDs and term frequency counts.
Interfaces
The system can run as a command-line program or expose a lightweight HTTP interface depending on the build configuration.
How It Works
Indexing
During indexing, each document is read, normalized, and tokenized. For each token, the engine updates the inverted index by adding or updating an entry in the postings list for that term. The final structure resembles:
term → { docID: frequency, ... }
Query Execution
When a query arrives, the system parses the input, retrieves the postings lists for relevant terms, and computes a relevance score for each candidate document. Documents are ranked by their scores and presented in descending order.
Project Structure
src/
├── index/
│   ├── InvertedIndex.java
│   ├── PostingList.java
│   └── DocumentStore.java
│
├── preprocessing/
│   ├── Tokenizer.java
│   ├── Normalizer.java
│   └── StopWords.java
│
├── search/
│   ├── QueryParser.java
│   ├── Searcher.java
│   └── ScoringModel.java
│
└── app/
    ├── Main.java
    └── WebServer.java
Getting Started
Clone the repository
git clone https://github.com/<your-username>/inverted-index-search.git
cd inverted-index-search
Build and run
For Java:
javac Main.java
java Main
For Python:
python app.py
Add documents
Place text files in the data/documents/ directory. The engine will index them at startup.
Example
Query:
search("information retrieval")
Sample output:
1. doc17.txt   score=0.742
2. doc03.txt   score=0.691
3. doc12.txt   score=0.655
Boolean examples:
search("machine AND learning")
search("deep OR neural")
Phrase query (if positional indexing is enabled):
search("\"natural language processing\"")
Performance Notes
Index lookup is generally constant time with hashing. Query evaluation time depends on the size of postings lists for the involved terms. Ranking involves computing scores across all candidate documents and sorting the results.
Possible Extensions
Add BM25 scoring
Compress postings lists
Persistent, disk-backed index
Distributed indexing
Web UI for interactive search
Query auto-suggestion
