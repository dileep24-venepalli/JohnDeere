// Online Java - IDE, Code Editor, Compiler

// Online Java is a quick and easy tool that helps you to build, compile, test your programs online.

// Write your Java code here

import java.util.*;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    
private static final Set<String> Common_words= new HashSet<>(Arrays.asList("the","of","to","and","a","in","is","it","you","that","he","was","for","on",
            "are","with","as","i","his","they","be","at","one","have","this","from","or",
            "had","by","not","word","but","what","some","we","can","out","other","were",
            "all","there","when","up","use","your","how","said","an","each","she"));
            
private static void processFileinLine(String line, Map<String, Integer> wordFrequency){
    String cleanline = line.toLowerCase().replaceAll("[^a-z]", " ");
    String[] words= cleanline.split("\\s+");
    for(String word:words){
        if(word.isEmpty()) continue;
        if(Common_words.contains(word)) continue;
        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) +1);
    }
    
}
  public static void testCase1() {
      System.out.println("Test Case 1: Basic word counting with common words excluded");
      Map<String, Integer> wordFrequency = new HashMap<>();
      
      processFileinLine("The whale is a great whale in the sea", wordFrequency);
      
      // Expected: "whale" appears 2 times, "great" and "sea" appear 1 time each
      // "the", "is", "a", "in" should be excluded
      
      System.out.println("Result: " + wordFrequency);
      assert wordFrequency.get("whale") == 2 : "Expected 'whale' count to be 2";
      assert wordFrequency.get("great") == 1 : "Expected 'great' count to be 1";
      assert wordFrequency.get("sea") == 1 : "Expected 'sea' count to be 1";
      assert !wordFrequency.containsKey("the") : "Common word 'the' should be excluded";
      System.out.println("✓ Test Case 1 Passed\n");
  }
  
  public static void testCase2() {
      System.out.println("Test Case 2: Punctuation removal and case insensitivity");
      Map<String, Integer> wordFrequency = new HashMap<>();
      
      processFileinLine("Hello! HELLO, hello... World? world.", wordFrequency);
      
      // Expected: "hello" appears 3 times, "world" appears 2 times
      // Punctuation should be removed, case should be normalized
      
      System.out.println("Result: " + wordFrequency);
      assert wordFrequency.get("hello") == 3 : "Expected 'hello' count to be 3";
      assert wordFrequency.get("world") == 2 : "Expected 'world' count to be 2";
      assert wordFrequency.size() == 2 : "Expected only 2 unique words";
      System.out.println("✓ Test Case 2 Passed\n");
  }
  
  public static void main(String args[]) throws Exception {
      
      // Run test cases
      testCase1();
      testCase2();
      
      System.out.println("All tests passed! Running main program...\n");
      
      String fileUrl= "https://www.gutenberg.org/files/2701/2701-0.txt";
      
      Map<String, Integer> wordFrequency= new HashMap<>();
      
      URL url = new URL(fileUrl);
      BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
      
      String line;
      while((line =reader.readLine())!=null){
          processFileinLine(line,wordFrequency);
          
      }
      
      reader.close();
      
      List<Map.Entry<String, Integer>> sortWords= new ArrayList<>(wordFrequency.entrySet());
      
      
      sortWords.sort((a,b) -> b.getValue() - a.getValue());
      
      
      for(int i =0 ; i < 50 && i < sortWords.size(); i++ ){
          Map.Entry<String,Integer> entry= sortWords.get(i);
          
          System.out.println(entry.getKey() +  "--" + entry.getValue());
      }
      
  }
      
}