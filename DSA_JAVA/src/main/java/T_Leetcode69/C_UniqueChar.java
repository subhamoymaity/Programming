package T_Leetcode69;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class C_UniqueChar {
   public static void  main(String[] args) {

   String s = "aabbbeer";
   HashMap<Character, Integer> map = new HashMap<>();
   //Set<Character>set=new LinkedHashSet<>() ;  // Hash set wiil not work if order matter in big case
      Set<Character>set=new HashSet<>();
   for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);

      if (map.containsKey(ch)) {
         map.put(ch, map.get(ch) + 1);
      } else {
         map.put(ch, 1);
      }
   }
      for(int i=0;i<s.length();i++){
         if(map.get(s.charAt(i))==1){
            set.add(s.charAt(i));
//            System.out.print(s.charAt(i) + " ");
         }
      }
      System.out.println(set);

//      System.out.println(map);
   // Print in required format
//   for (char key : map.keySet()) {
//      System.out.print(key + ":" + map.get(key) + ", ");
//   }
}

}
