package DP;

public class B_equalSumPartition {
   public static boolean subsetSum(int []arr,int w,int n){

      // DP table
      boolean [][]t=new boolean[n+1][w+1];

      //initialization
      for (int i = 0; i <= n; i++) {
         t[i][0] = true;   // sum 0 is always possible
      }
      for (int j = 1; j <= w; j++) {
         t[0][j] = false;  // no elements → no sum
      }

      // DP logic
      for (int i=1;i<=n;i++){
         for(int j=1;j<=w;j++){
            if(arr[i-1]<=j){
               t[i][j]=t[i-1][j-arr[i-1]] || t[i-1][j];
            }else{
               t[i][j]= t[i-1][j];
            }
         }
      }
      return t[n][w];
   }
   public static boolean equalSumPartition(int []arr){
      int n=arr.length;
      int sum=0;
      for(int i=0;i<n;i++){
         sum=sum+arr[i];
      }
      if(sum % 2!=0){
         return false;
      }
      else {
         return subsetSum(arr,sum/2,n);
      }
   }

   public static void main(String[] args) {
      int[] arr={2,3,7,8,10};
      boolean ans=equalSumPartition(arr);

      System.out.println(ans);
   }
}


