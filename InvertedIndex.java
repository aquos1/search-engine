import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
// Yash Kulkarni
// 04/09/2025
// CSE 123 
// C0: Search Engine
// TA: Srihari

// Class Inverted Index implements the inverted index data structure that map words to media objects 
// that have those words in them. 
// The index is case insensitive by converting the words to lowercase.
public class InvertedIndex {
    
    // B: process the media objects so it can build a case insensitive inverted index. 
    // The words are used as a key to point to all media objecets containing token.
    // E: the files or scanner content should not be null. 
    // R: returns a TreeMap where the key will be a case insensitive string from media content. 
    // if the input is empty, the return map is also empty.
    // P: the only new parameter is files. files is the list of media objects that require indexing. 
    public static Map<String, Set<Media>> createIndex(List<Media> files){
    Map<String, Set<Media>> index = new TreeMap<>();
    for (Media document : files) {
        List<String> content = document.getContent();
        for (String token : content) {
            String lowerToken = token.toLowerCase();
        
            if (!index.containsKey(lowerToken)) {
                index.put(lowerToken, new HashSet<>());
            }
            index.get(lowerToken).add(document);
            }
        }

    return index;
    
    }
}
