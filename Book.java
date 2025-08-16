import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
// Yash Kulkarni
// 04/09/2025
// CSE 123 
// C0: Search Engine
// TA: Srihari

// This class is a book is implementing the Media and Comparable interfaces. 
// the Book is a type of Media for this search engine.
// this class has methods that return titles, authors, adds ratings given,
// returns the number of ratings given, returns average rating, and prints out 
// a toString containing content related to Book. 
public class Book implements Media, Comparable<Book>{
    private String title;
    private List<String> authors;
    private List<String> contentList;
    private List<Integer> ratings;
    
    // B: the constructor will create a new object and insert scanner content.
    // E: title, authors, and scanner should not be null.
    // R: n/a constructor.
    // P: title is the title of the Book. authors are the people who wrote the book. 
    // content is the scanner extracting info of the book.
    public Book(String title, List<String> authors, Scanner content) {
        this.title = title;
        this.authors = new ArrayList<>(authors);;
        this.contentList = new ArrayList<>();
        this.ratings = new ArrayList<>();

        // add scanner content to the arraylist for processing later
        while (content.hasNext()) {
            contentList.add(content.next());
        }
    }
    
    // B: returns book title as string.
    // E: n/a
    // R: returns the title of book.
    // P: n/a
    public String getTitle(){
        return title;
    }
    
    // B: returns authors of media as list containing string.
    // E: n/a
    // R: returns the authors of media as a list of strings.
    // P: n/a
    public List<String> getArtists(){
        return authors;
    }

    // B: adds a new rating for this book.
    // E: n/a
    // R: returns the authors of media as a list of strings.
    // P: score is the rating thats given to the book (non negative).
    public void addRating(int score){
        ratings.add(score);
    }
        
    // B: obtains number of ratings this book has gotten. 
    // E: n/a
    // R: returns the number of ratings for this book.
    // P: n/a
    public int getNumRatings(){
        return ratings.size();
    }

    // B: calculates average number of ratings this book has gotten. 
    // E: n/a
    // R: returns average number of ratings this book has gotten. 
    // R: if no ratings exist, returns 0. 
    // P: n/a     
    public double getAverageRating(){
        double sum = 0;
        if (ratings.size() > 0) {
            for (double values : ratings){
                sum += values;
            }
            return sum/ratings.size();
        } else {
            return sum;
        } 
    }    

    // B: returns tokens from books content.   
    // E: n/a
    // R: content is returned in a list. 
    // R: if there is no content, returns empty list. 
    // P: n/a     
    public List<String> getContent(){
        return contentList;
        
    }

    // B: Creates a string of titles, authors, and rating info of the book.
    // B: the format will be "<title> by [<authors>]" if there are zero ratings,
    // B: the format if there are 1 or more ratings will be  
    // B: "<title> by [<authors>]: <average rating> (<num ratings> ratings)"
    // B: the average rating is rounded to at most two decimal places.
    // E: n/a
    // R: returns a formatted string. 
    // P: n/a    
    public String toString() {
        String authorsString = this.authors.toString();
        String authorsFormatted = authorsString.substring(1, authorsString.length() - 1);
        String result = title + " by [" + authorsFormatted + "]";
        if (!ratings.isEmpty()) {
            String formattedAvg = String.format("%.2f", getAverageRating());
            result += ": " + formattedAvg;
            result += " (" + ratings.size() + " ratings)";
        }
        return result;
    }

    // B: Compares two books using average rating.
    // E: books should not be null.
    // R: returns 0 if the average ratings are equal
    // R: returns 1 if the selected book has a higher average than the other book.
    // R: returns -1 if the other book has a higher rating than the other book. 
    // P: other is the book that is compared against.     
    public int compareTo(Book other){
        if (this.getAverageRating() == other.getAverageRating()) {
            return 0;
        }
        else if (this.getAverageRating() > other.getAverageRating()) {
            return 1;
        } 
        else {
            return -1;
        }
    }

}

