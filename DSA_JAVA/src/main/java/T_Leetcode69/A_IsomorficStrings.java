package T_Leetcode69;
//205
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class A_IsomorficStrings {

   // Method to check isomorphic strings
   public static boolean isIsomorphic(String s, String t) {

      if (s.length() != t.length())
         return false;

      HashMap<Character, Character> map = new HashMap<>();
      HashSet<Character> used = new HashSet<>();

      for (int i = 0; i < s.length(); i++) {
         char c1 = s.charAt(i);
         char c2 = t.charAt(i);

         if (map.containsKey(c1)) {
            if (map.get(c1) != c2) {  //the value stored in the map for key 'g' is 'd    it is not assignment
               return false;
            }
         } else {
            if (used.contains(c2)) {
               return false;
            }
            map.put(c1, c2);
            used.add(c2);
         }
      }
      return true;
   }

   public static void main(String[] args) {

      String s="abb";
      String t="add";

      boolean result = isIsomorphic(s, t);

      if (result) {
         System.out.println("The strings are Isomorphic ✅");
      } else {
         System.out.println("The strings are NOT Isomorphic ❌");
      }
   }
}

