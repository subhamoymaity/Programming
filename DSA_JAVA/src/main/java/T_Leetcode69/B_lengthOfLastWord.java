package T_Leetcode69;
//58
public class B_lengthOfLastWord {
public static int lengthOfLastWord(String s){
   String []words=s.trim().split("\\s+");
   int i=words.length-1;   //i=last word index
   return words[i].length();
}

   public static void main(String[] args){
      String s="   see   on the moon";
      int length=lengthOfLastWord(s);
      System.out.println(length);
   }
}
