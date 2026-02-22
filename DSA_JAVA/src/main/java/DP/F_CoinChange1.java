package DP;

public class F_CoinChange1 {
   public static int change(int amount, int[] coins) {

      int m=coins.length;
      int [][]t=new int[m+1][amount+1];

      for(int i=0;i<=m;i++){
         t[i][0]=1; // 1 way to make amount 0
      }
      for (int j = 1; j <= amount; j++) {
         t[0][j] = 0;   // no coins → no way
      }

      // DP (Unbounded Knapsack)
      for(int i=1;i<=m;i++){
         for(int j=1;j<=amount;j++){
            if(coins[i-1]<=j){
               t[i][j]=t[i][j-coins[i-1]]+t[i-1][j];
            }else {
               t[i][j]=t[i-1][j];
            }
         }
      }

      return t[m][amount];
   }
   public static void main(String[] args) {
      int [] coins = {1,2,5};
      int amount=5;
      int s=change(amount,coins);
      System.out.println(s);
   }
}
