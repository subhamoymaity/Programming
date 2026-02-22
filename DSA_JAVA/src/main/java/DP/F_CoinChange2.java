package DP;

public class F_CoinChange2 {
   public static int change(int amount, int[] coins) {

      int m=coins.length;
      int [][]t=new int[m+1][amount+1];

      for(int i=0;i<=m;i++){
         t[i][0]=0; // To make amount 0, we need 0 coins
      }
      for (int j = 1; j <= amount; j++) {
         t[0][j] = Integer.MAX_VALUE -1;   //With 0 coins, we cannot make any positive amount
      }

      // DP (Unbounded Knapsack)
      for(int i=1;i<=m;i++){
         for(int j=1;j<=amount;j++){
            if(coins[i-1]<=j){
               t[i][j]=Math.min(
                      1+t[i][j-coins[i-1]],
                      t[i-1][j]);
            }else {
               t[i][j]=t[i-1][j];
            }
         }
      }

      return  (t[m][amount] == Integer.MAX_VALUE - 1) ? -1 : t[m][amount];
   }
   public static void main(String[] args) {
      int [] coins = {1,2,5};
      int amount=11;
      int s=change(amount,coins);
      System.out.println(s);
   }
}
