package C_ArrayOperation;

import java.util.Scanner;

public class D_DelFirst {

   public static int delFirst(int[] arr, int n) {
      if (n == 0) {
         System.out.println("Array is empty.");
         return n;
      } else {
         for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
         }
         return n - 1;
      }
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = new int[10]; // Max 10 elements as in your C code

      System.out.print("Enter the number of elements: ");
      int n = sc.nextInt();

      System.out.println("Enter the elements:");
      for (int i = 0; i < n; i++) {
         arr[i] = sc.nextInt();
      }

      n = delFirst(arr, n); // Time complexity O(n)

      System.out.print("Updated array: ");
      for (int i = 0; i < n; i++) {
         System.out.print(arr[i] + " ");
      }

      sc.close();
   }
}

