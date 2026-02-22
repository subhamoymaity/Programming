package DP;

public class C_countSubsets {
   public static int subsetSum(int []arr,int w,int n) {

      // DP table
      int[][] t = new int[n + 1][w + 1];

      // Initialization   (Best)
      for (int i = 0; i <= n; i++) {
         t[i][0] = 1;   // sum 0 is always possible
      }

      for (int j = 1; j <= w; j++) {
         t[0][j] = 0;  // no elements → no sum
      }


      // DP logic
      for (int i = 1; i <= n; i++) {
         for (int j = 1; j <= w; j++) {
            if (arr[i - 1] <= j) {
               t[i][j] = t[i - 1][j - arr[i - 1]] + t[i - 1][j];
            } else {
               t[i][j] = t[i - 1][j];
            }
         }
      }
      return t[n][w];

   }

   public static void main(String[] args) {
      int[] arr={2,3,5,6,8,10};
      int n=arr.length;
      int w=11;
      int ans=subsetSum(arr,w,n);
      System.out.println(ans);
   }

}

