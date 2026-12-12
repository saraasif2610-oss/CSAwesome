import java.util.Scanner;
import java.io.File;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Random;
import java.io.*;

/**
 * Class that contains helper methods for the Review Lab
 * (method removePunctuation() was added from teacher code)
 **/
public class Review {
  
  private static HashMap<String, Double> sentiment = new HashMap<String, Double>();
  private static ArrayList<String> posAdjectives = new ArrayList<String>();
  private static ArrayList<String> negAdjectives = new ArrayList<String>();
 
  
  private static final String SPACE = " ";
  
  static{
    try {
      Scanner input = new Scanner(new File("cleanSentiment.csv"));
      while(input.hasNextLine()){
        String[] temp = input.nextLine().split(",");
        sentiment.put(temp[0],Double.parseDouble(temp[1]));
        //System.out.println("added "+ temp[0]+", "+temp[1]);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing cleanSentiment.csv");
    }
  
  
  //read in the positive adjectives in positiveAdjectives.txt
     try {
      Scanner input = new Scanner(new File("positiveAdjectives.txt"));
      while(input.hasNextLine()){
        String temp = input.nextLine().trim();
        System.out.println(temp);
        posAdjectives.add(temp);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing postitiveAdjectives.txt\n" + e);
    }   
 
  //read in the negative adjectives in negativeAdjectives.txt
     try {
      Scanner input = new Scanner(new File("negativeAdjectives.txt"));
      while(input.hasNextLine()){
        negAdjectives.add(input.nextLine().trim());
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing negativeAdjectives.txt");
    }   
  }
  
  /** 
   * returns a string containing all of the text in fileName (including punctuation), 
   * with words separated by a single space 
   */
  public static String textToString( String fileName )
  {  
    String temp = "";
    try {
      Scanner input = new Scanner(new File(fileName));
      
      //add 'words' in the file to the string, separated by a single space
      while(input.hasNext()){
        temp = temp + input.next() + " ";
      }
      input.close();
      
    }
    catch(Exception e){
      System.out.println("Unable to locate " + fileName);
    }
    //make sure to remove any additional space that may have been added at the end of the string.
    return temp.trim();
  }
  
  /**
   * @returns the sentiment value of word as a number between -1 (very negative) to 1 (very positive sentiment) 
   */
  public static double sentimentVal( String word )
  {
    try
    {
      return sentiment.get(word.toLowerCase());
    }
    catch(Exception e)
    {
      return 0;
    }
  }
  
  /**
   * Returns the ending punctuation of a string, or the empty string if there is none 
   */
  public static String getPunctuation( String word )
  { 
    String punc = "";
    for(int i=word.length()-1; i >= 0; i--){
      if(!Character.isLetterOrDigit(word.charAt(i))){
        punc = punc + word.charAt(i);
      } else {
        return punc;
      }
    }
    return punc;
  }
  
  /**
   * Returns the word after removing any beginning or ending punctuation
   */
  public static String removePunctuation( String word )
  {
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(0)))
    {
      word = word.substring(1);
    }
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(word.length()-1)))
    {
      word = word.substring(0, word.length()-1);
    }
    
    return word;
  }
  
  /** 
   * Randomly picks a positive adjective from the positiveAdjectives.txt file and returns it.
   */
  public static String randomPositiveAdj()
  {
    int index = (int)(Math.random() * posAdjectives.size());
    return posAdjectives.get(index);
  }
  
  /** 
   * Randomly picks a negative adjective from the negativeAdjectives.txt file and returns it.
   */
  public static String randomNegativeAdj()
  {
    int index = (int)(Math.random() * negAdjectives.size());
    return negAdjectives.get(index);
    
  }
  
  /** 
   * Randomly picks a positive or negative adjective and returns it.
   */
  public static String randomAdjective()
  {
    boolean positive = Math.random() < .5;
    if(positive){
      return randomPositiveAdj();
    } else {
      return randomNegativeAdj();
    }
  }

/** Activity 2: totalSentiment()
  * Write the code to total up the sentimentVals of each word in a review.
 */
  public static double totalSentiment(String filename)
  {
   double totalSent = 0;
      String text = textToString(filename);
      while (text.indexOf(" ")>-1) {
          int indexL= text.indexOf(" ");
          String word = text.substring(0,indexL);
          double senti = sentimentVal(word);
          totalSent+=senti;
          text=text.substring(indexL+1);
      }
      double fsenti = sentimentVal(text);
      totalSent+=fsenti;
      return totalSent;
  }


  public static int starRating(String filename)
  {
    // call the totalSentiment method with the fileName
    double val = totalSentiment(filename);
    // determine number of stars between 0 and 4 based on totalSentiment value
    int stars = 0; // change this!
    // write if statements here
    if (val <- 2) stars=0;
    else if (val <- 1) stars=1;
    else if (val<0) stars=2;
    else if (val<3) stars=3;
    else stars=4;
    // return number of stars
    return stars;
}


  // Sara Asif 12/11/2026
  public static String fakeReview(String filename)
  {
    String fakeRev="";
    String text = textToString(filename);
      while (text.indexOf(" ")>-1) {
          int indexL= text.indexOf(" ");
          String word = text.substring(0,indexL+1);
          if (word.indexOf("*")==0) {
            if (sentimentVal(word.substring(1,indexL))<0)
              word=randomPositiveAdj()+" ";
            else
              word=randomNegativeAdj()+" ";
          }
          fakeRev+=word;
          text=text.substring(indexL+1);
      }
      if (sentimentVal(text.substring(1,text.length()))<0)
        text=randomPositiveAdj()+" ";
      else 
        text=randomNegativeAdj()+" ";
      fakeRev+=text;
      return fakeRev;
  }

  //Sara Asif 12/11/2026
  public static String flagComment(String filename)
  {
    String text=textToString(filename);
    double senti=totalSentiment(filename);
    int exclam = 0;
    for (int i=0; i<text.length(); i++) {
      if (text.substring(i,i+1).equals("!"))
        exclam++;
    }
    if (senti<-2 && exclam>=2) {
      return "Hostile Comment";
    }
    else if (senti<-0.5 && exclam>=3) {
      return "Flagged";
    }
    else {
      return "Approved";
    }
  }
}


