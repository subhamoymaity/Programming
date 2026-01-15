package org.Infosys;

public class Ecception {
   public static void main(String[] args) {

      int x = 3;
      int y = 0;

      try {
         int result = x / y;
         System.out.println("Result = " + result);
      }
      catch (ArithmeticException e) {
         System.out.println("Error: Cannot divide by zero!");
      }

      int[]arr =new int[3];
      try {
         arr[0] = 10;
         arr[1] = 11;
         arr[2] = 12;
         arr[3] = 13;

         for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
         }
      }
      catch (ArrayIndexOutOfBoundsException e) {
         System.out.println("Error: " + e.getMessage());
         System.out.println("Index out of bounds!");
      }

   }
}
