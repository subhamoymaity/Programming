package T_Leetcode69;
import java.util.*;

public class B_MedianSortedArrays {

   // Method to find median
   public static double findMedianSortedArrays(int[] A, int[] B) {

      // Always binary search on smaller array
      if (A.length > B.length)
         return findMedianSortedArrays(B, A);

      int m = A.length;
      int n = B.length;

      int low = 0, high = m;

      while (low <= high) {

         int cutA = (low + high) / 2;
         int cutB = (m + n + 1) / 2 - cutA;

         int leftA  = (cutA == 0) ? Integer.MIN_VALUE : A[cutA - 1];
         int rightA = (cutA == m) ? Integer.MAX_VALUE : A[cutA];

         int leftB  = (cutB == 0) ? Integer.MIN_VALUE : B[cutB - 1];
         int rightB = (cutB == n) ? Integer.MAX_VALUE : B[cutB];

         if (leftA <= rightB && leftB <= rightA) {
            if ((m + n) % 2 == 0) {
               return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;
            } else {
               return Math.max(leftA, leftB);
            }
         } else if (leftA > rightB) {
            high = cutA - 1;
         } else {
            low = cutA + 1;
         }
      }

      return 0.0; // unreachable
   }

   // main method to test
   public static void main(String[] args) {
      int[] nums1 = {1, 4, 6};
      int[] nums2 = {4, 5, 7};

      double median = findMedianSortedArrays(nums1, nums2);
      System.out.println("Median is: " + median);
   }
}
