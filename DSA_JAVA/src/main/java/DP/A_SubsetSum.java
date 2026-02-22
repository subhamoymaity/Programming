package DP;

public class A_SubsetSum {

   public static boolean subsetSum(int []arr,int w,int n) {

      // DP table
      boolean[][] t = new boolean[n + 1][w + 1];

      //initialization
      for (int i = 0; i <= n; i++) {
         for (int j = 0; j <= w; j++) {
            if (i == 0) {
               t[i][j] = false;
            } else {
               t[i][j] = true;
            }
         }
      }
/*      // Initialization   (Best)
      for (int i = 0; i <= n; i++) {
         t[i][0] = true;   // sum 0 is always possible
      }

      for (int j = 1; j <= w; j++) {
         t[0][j] = false;  // no elements → no sum
      }
 */

      // DP logic
      for (int i = 1; i <= n; i++) {
         for (int j = 1; j <= w; j++) {
            if (arr[i - 1] <= j) {
               t[i][j] = t[i - 1][j - arr[i - 1]] || t[i - 1][j];
            } else {
               t[i][j] = t[i - 1][j];
            }
         }
      }
      return t[n][w];

   }

   public static void main(String[] args) {
      int[] arr={2,3,7,8,10};
      int n=arr.length;
      int w=11;
      boolean ans=subsetSum(arr,w,n);
      System.out.println(ans);
   }
}
