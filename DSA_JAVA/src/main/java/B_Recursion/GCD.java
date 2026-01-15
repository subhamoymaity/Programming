package B_Recursion;

public class GCD {
   // Recursive method to find GCD
   static int gcd(int n2, int n1) {
      if (n2 % n1 == 0) {
         return n1;
      } else {
         return gcd(n1, n2 % n1);
      }
   }

   public static void main(String[] args) {
      int n1 = 15;
      int n2 = 18;

      int g = gcd(n2, n1);
      System.out.println("GCD is: " + g);
   }
}
