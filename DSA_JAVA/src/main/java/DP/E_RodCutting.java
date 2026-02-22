package DP;

public class E_RodCutting {
public static int cutRod(int[] len, int[] price, int n){
   int m=len.length;
   int [][]t=new int[m+1][n+1];

   for(int i=0;i<=m;i++){
      t[i][0]=0;
   }
   for(int j=0;j<=n;j++){
      t[0][j]=0;
   }

   //DP solution
   for(int i=1;i<=m;i++){
      for(int j=1;j<=n;j++){
         if(len[i-1]<=j){
            t[i][j]=Math.max(
                   price[i-1]+t[i][j-len[i-1]],
                   t[i-1][j]
            );
         }else {
            t[i][j] = t[i - 1][j];
         }
      }
   }

   return t[m][n];
}
   public static void main(String[] args) {
      int[] len = {1, 2, 3, 4};
      int[] price = {2, 5, 7, 8};
      int n = 5; //Total rod length
      System.out.println("Max Profit = " + cutRod(len, price, n));
   }
}
