package T_Leetcode69;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class C_LSubString {

//   public static int lengthOfLongestSubstring(String s) {
//      int res = 0;
//      int left = 0;
//
//      Map<Character, Integer> map = new HashMap<>();
//      char[] arr = s.toCharArray();
//
//      for (int right = 0; right < arr.length; right++) {
//         int idx = map.getOrDefault(arr[right], -1);
//
//         if (idx != -1) {
//            left = Math.max(left, idx + 1);
//         }
//
//         map.put(arr[right], right);
//         res = Math.max(res, right - left + 1);
//      }
//      return res;
//   }

   public static int lengthOfLongestSubstring(String s) {
      int left = 0, res = 0;
      Set<Character> set = new HashSet<>();

      for (int right = 0; right < s.length(); right++) {
         char ch = s.charAt(right);

         // Remove until duplicate is gone
         while (set.contains(ch)) {
            set.remove(s.charAt(left));
            left++;
         }

         set.add(ch);
         res = Math.max(res, right - left + 1);
      }

      return res;
   }
   // IntelliJ entry point
   public static void main(String[] args) {

      String s1 = "abcadabb";
      System.out.println(lengthOfLongestSubstring(s1)); // 3
   }
}

