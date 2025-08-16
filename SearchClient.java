import java.io.*;
import java.util.*;
// Yash Kulkarni
// 04/09/2025
// CSE 123 
// C0: Search Engine
// TA: Srihari

/// This class allows users to find and rate books within BOOK_DIRECTORY
// containing certain terms
public class SearchClient {
    //fields/parameters. the parameters BOOK_DIRECTORY and RAND 
    public static final String BOOK_DIRECTORY = "./books";
    private static final Random RAND = new Random();

    // Some class constants you can play around with to give random ratings to the uploaded books!
    public static final int MIN_RATING = 0;
    public static final int MAX_RATING = 10;
    public static final int MIN_NUM_RATINGS = 2;
    public static final int MAX_NUM_RATINGS = 100;

    public static void main(String[] args) throws FileNotFoundException {
        //two new objects referenced from book class
        Scanner console = new Scanner(System.in);
        List<Media> media = new ArrayList<>(loadBooks());
        
        //map called index
        Map<String, Set<Media>> index = createIndex(media);

        System.out.println("Welcome to the CSE 123 Search Engine!");
        String command = "";
        while (!command.equalsIgnoreCase("quit")) {
            System.out.println("What would you like to do? [Search, Rate, Quit]");
            System.out.print("> ");
            command = console.nextLine();

            if (command.equalsIgnoreCase("search")) {
                searchQuery(console, media, index);
            } else if (command.equalsIgnoreCase("rate")) {
                addRating(console, media);
            } else if (!command.equalsIgnoreCase("quit")) {
                System.out.println("Invalid command, please try again.");
            }
        }
        System.out.println("See you next time!");
    }
    
    // B: Creates a case-insensitive inverted index from list of all media documents. 
    // E: title, authors, and scanner should not be null.
    // R: n/a constructor.
    // P: documents is the parameter - it is a list of media. 
    public static Map<String, Set<Media>> createIndex(List<Media> documents) {
        Map<String, Set<Media>> index = new TreeMap<>();
        
        for (Media doc : documents) {
            for (String word : doc.getContent()) {
                String key = word.toLowerCase();
                
                if (!index.containsKey(key)) {
                    index.put(key, new HashSet<>());
                }
                index.get(key).add(doc);
            }
        }
        
        return index;
    }

    // B: Searches for media containing the tokens from query. 
    // B: Finds media that contain every word in query.
    // E: n/a
    // R: returns media that contain all the words in the query. 
    // R: if there are no media that contain all the words, returns empty treeset.
    // P: index maps the tokens to media that has them.
    // P: query is the string that possesses the words that act as tokens.
    public static Set<Media> search(Map<String, Set<Media>> index, String query) {
        Set<Media> results = null;
        for (String token : query.toLowerCase().split("\\s+")) {
            if (!token.isEmpty()) {
                Set<Media> matches;
                if (index.containsKey(token)) {
                    matches = index.get(token);
                } else {
                    matches = new HashSet<>();
                }
                if (results == null) {
                    results = new HashSet<>(matches);
                } else {
                    results.retainAll(matches);
                }
            }
        }      
        if (results == null) {
            return new TreeSet<>();
        } else {
            return new TreeSet<>(results);
        }
    }
    
    // Allows the user to search a specific query using the provided 'index' to find appropraite
    //  Media entries.
    //
    // Parameters:
    //   console - the Scanner to get user input from. Should be non-null
    //   index - an inverted index mapping terms to the Set of media containing those terms.
    //           Should be non-null
    public static void searchQuery(Scanner console, List<Media> documents, 
                                Map<String, Set<Media>> index) {
        System.out.println("Enter query:");
        System.out.print("> ");
        String query = console.nextLine();

        Set<Media> result = search(index, query);
        
        if (result.isEmpty()) {
            System.out.println("\tNo results!");
        } else {
            for (Media m : result) {
                System.out.println("\t" + m.toString());
            }
        }
    }

    // Allows the user to add a rating to one of the options wthin 'media'
    //
    // Parameters:
    //   console - the Scanner to get user input from. Should be non-null.
    //   media - list of all media options loaded into the search engine. Should be non-null.
    public static void addRating(Scanner console, List<Media> media) {
        for (int i = 0; i < media.size(); i++) {
            System.out.println("\t" + i + ": " + media.get(i).toString());
        }
        System.out.println("What would you like to rate (enter index)?");
        System.out.print("> ");
        int choice = Integer.parseInt(console.nextLine());
        if (choice < 0 || choice >= media.size()) {
            System.out.println("Invalid choice");
        } else {
            System.out.println("Rating [" + media.get(choice).getTitle() + "]");
            System.out.println("What rating would you give?");
            System.out.print("> ");
            int rating = Integer.parseInt(console.nextLine());
            media.get(choice).addRating(rating);
        }
    }

    // Loads all books from BOOK_DIRECTORY. Assumes that each book starts with two lines -
    //      "Title: " which is followed by the book's title
    //      "Author: " which is followed by the book's author
    //
    // Returns:
    //   A list of all book objects corresponding to the ones located in BOOK_DIRECTORY
    public static List<Media> loadBooks() throws FileNotFoundException {
        List<Media> ret = new ArrayList<>();
        
        File dir = new File(BOOK_DIRECTORY);
        for (File f : dir.listFiles()) {
            Scanner sc = new Scanner(f, "utf-8");
            String title = sc.nextLine().substring("Title: ".length());
            List<String> author = List.of(sc.nextLine().substring("Author: ".length()));

            Media book = new Book(title, author, sc);

            // Adds random ratings to 'book' based on the class constants. 
            // Feel free to comment this out.
            int minRating = RAND.nextInt(MIN_RATING, MAX_RATING + 1);
            addRatings(minRating, Math.min(MAX_RATING, RAND.nextInt(minRating, MAX_RATING + 1)),
                        RAND.nextInt(MIN_NUM_RATINGS, MAX_NUM_RATINGS), book);
            ret.add(book);
        }

        return ret;
    }

    // Adds ratings to the provided media numRatings amount of times. Each rating is a random int
    // between minRating and maxRating (inclusive).
    private static void addRatings(int minRating, int maxRating, int numRatings, Media media) {
        for (int i = 0; i < numRatings; i++) {
            media.addRating(RAND.nextInt(minRating, maxRating + 1));
        }
    }
}
