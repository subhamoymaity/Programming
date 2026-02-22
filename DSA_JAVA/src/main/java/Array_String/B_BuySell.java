package Array_String;

public class B_BuySell {
   public static int maxProfit(int []price){
     int minPrice=price[0] ;
     int maxProfit=0;
     for(int i=1;i<price.length;i++){
        if(price[i]<minPrice){
           minPrice=price[i];
        }
        else {
           maxProfit=Math.max(maxProfit,price[i]-minPrice);
        }
     }
      return maxProfit;
   }
   public static void main(String[] args) {
      int []arr={7,1,5,3,6,4};
      int profit =maxProfit(arr);
      System.out.println(profit);
   }
}
