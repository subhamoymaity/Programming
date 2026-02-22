package T_Leetcode69;
//1455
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
   /*
    public static int isPrefixWord(String sentence, String searchWord) {
    String[] words = sentence.split(" ");

    for (int i = 0; i < words.length; i++) {
        String word = words[i];
        // if searchWord is longer, it cannot be prefix
        if (searchWord.length() > word.length())
            continue;

        int j = 0;
        while (j < searchWord.length() &&
               word.charAt(j) == searchWord.charAt(j)) {
            j++;
        }
        // if all characters matched
        if (j == searchWord.length()) {
            return i + 1;   // 1-based index
        }
    }
    return -1;
}
    */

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
