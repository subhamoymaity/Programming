package T_Leetcode69;

import java.util.HashMap;

public class C_Frequency {
   public static void main(String[] args) {

      String s = "aaavvddeeerr";
      HashMap<Character, Integer> map = new HashMap<>();

//      for (int i = 0; i < s.length(); i++) {
//         char ch = s.charAt(i);
//
//         if (map.containsKey(ch)) {
//            map.put(ch, map.get(ch) + 1);
//         } else {
//            map.put(ch, 1);
//         }
//      }

//      char []arr=s.toCharArray();
//
//      for (int i = 0; i < arr.length; i++) {
//         int id=map.getOrDefault(arr[i],0);
//         map.put(arr[i],id+1);
//      }

      for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         int id=map.getOrDefault(ch,0);
                map.put(ch,id+1);
      }

//      System.out.println(map);
      // Print in required format
      for (char key : map.keySet()) {
         System.out.print(key + ":" + map.get(key) + ", ");
      }
   }
}



