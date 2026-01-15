package C_ArrayOperation;

import java.util.Scanner;

public class D_AddAtBeginning {

   public static int addBeg(int[] arr, int n, int data) {
      for (int i = n - 1; i >= 0; i--) {
         arr[i + 1] = arr[i];
      }
      arr[0] = data;
      return n + 1;
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] arr = new int[10]; // Max size is 10 like C version

      System.out.print("The no. of elements: ");
      int n = sc.nextInt();

      System.out.print("Each element is: ");
      for (int i = 0; i < n; i++) {
         arr[i] = sc.nextInt();
      }

      n = addBeg(arr, n, 3); // Add 3 at the beginning

      System.out.print("The updated array: ");
      for (int i = 0; i < n; i++) {
         System.out.print(arr[i] + " ");
      }

      sc.close();
   }
}

