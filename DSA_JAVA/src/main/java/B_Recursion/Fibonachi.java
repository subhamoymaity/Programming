package B_Recursion;

import java.util.Scanner;

public class Fibonachi {
public static int fibonachi(int n){
   if (n==0){
      return 0;
   }else if(n==1){
      return 1;
   }
   else {
      return fibonachi(n-1)+fibonachi(n-2);
   }
}

   public static void main(String[] args){
      Scanner r=new Scanner(System.in);
      System.out.println("Enter the no of term...");
      int n = r.nextInt();
      for (int i=0;i<n;i++){
         System.out.println(fibonachi(i));
      }
   }
}
