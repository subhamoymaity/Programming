package T_Leetcode69;

import java.util.Scanner;

public class A_PrefixOfWord {
   public static int isPrefixWord(String sentence,String searchWord){
      String[]words= sentence.split(" ");
      for(int i=0;i<words.length;i++){
         if(words[i].startsWith(searchWord))
            return i+1;
      }
      return -1;
   }

   public static void main(String[] args){
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter the sentence");
      String sentence=sc.nextLine();
      System.out.println("Enter the search word");
      String word=sc.nextLine();
      int index=isPrefixWord(sentence,word);
      System.out.println(index);
   }
}
