package S_Stiver79;

import java.util.*;

public class A_3sumHashing {

   public static void ThreeSum(int[] arr, int n) {

      Set<List<Integer>> set = new HashSet<>();
      for (int i = 0; i < n; i++) {
         Set<Integer> seen = new HashSet<>();   // stores visited nums for this i
         for (int j = i + 1; j < n; j++) {
            int third = -(arr[i] + arr[j]);   // value needed so sum = 0
            if (seen.contains(third)) {
               // Make triplet
               List<Integer> temp = Arrays.asList(arr[i], arr[j], third);
               Collections.sort(temp);

               set.add(temp); // avoid duplicates
            }
            seen.add(arr[j]);   // mark j-th value as seen
         }
      }
      System.out.println(set);
   }

   public static void main(String[] args) {

      int arr[] = {-1, 0, 1, 2, -1, -4};
      int n = arr.length;
      ThreeSum(arr, n);
   }
}

