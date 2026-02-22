package DP;

public class E_CountSubsetWithGivenDiff {
   public static int countSubsetWithDiff(int[] arr, int diff) {
      int n = arr.length;
      int w = 0; // w = total sum

      for(int x:arr){
         w=w+x;
      }
      int target = (w + diff) / 2;
      int[][] t = new int[n + 1][target + 1];
/*
      // initialization
      t[0][0] = 1;
*/
      // Initialization   (Best)
      for (int i = 0; i <= n; i++) {
         t[i][0] = 1;   // sum 0 is always possible
      }
      for (int j = 1; j <= target; j++) {
         t[0][j] = 0;  // no elements → no sum
      }
// DP logic
      for (int i = 1; i <= n; i++) {
         for (int j = 0; j <= target; j++) {
            if (arr[i - 1] <= j) {
               t[i][j] = t[i - 1][j] + t[i - 1][j - arr[i - 1]];
            } else {
               t[i][j] = t[i - 1][j];
            }
         }
      }
      return t[n][target] ;
   }

   public static void main(String[] args) {
      int[] arr = {1, 1, 2, 3};
      int diff = 1;

      System.out.println(countSubsetWithDiff(arr, diff));
   }
}
