package B_Recursion;

public class GCD2 {
   public static void main(String[] args) {
      int a = 12, b = 8, gcd = 0;

      for (int i = 1; i <= a && i <= b; i++) {
         if (a % i == 0 && b % i == 0) {
            gcd = i;
         }
      }

      System.out.println("GCD is " + gcd);
   }
}

