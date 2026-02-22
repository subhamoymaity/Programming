package DP;

public class D_minSubsetSumDiff {
   public static int minSubsetSumDiff(int []arr){
      int n=arr.length;
      int w=0;  // total sum
      for (int k : arr) {
         w = w + k;
      }
      boolean [][]t=new boolean[n+1][w+1];

      for(int i=0;i<=n;i++){
         t[i][0]=true;
      }
      for(int j=0;j<=w;j++){
         t[0][j]=false;
      }
      for(int i=1;i<=n;i++){
         for(int j=1;j<=w;j++){
            if(arr[i-1]<=j){
              t[i][j]=t[i-1][j-arr[i-1]] || t[i-1][j];
            }
            else {
               t[i][j]=t[i-1][j];
            }
         }
      }

      int minDiff=Integer.MAX_VALUE;
      for(int s1=0;s1<=w/2;s1++){
         if(t[n][s1]){
            minDiff=Math.min(minDiff,w-2*s1);
         }
      }

      return minDiff;
   }

   public static void main(String[] args) {
      int[] arr = {1,6,11,5};
      System.out.println(minSubsetSumDiff(arr));
   }
}
