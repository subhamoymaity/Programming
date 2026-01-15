package D_Searching;

import java.util.Scanner;

public class LS_Recursion {
   public static int linearSearch(int[] arr, int index, int item) {
      // Base case
      if (index== arr.length) {
         return 0;
      }
      if (arr[index] == item) {
         return 1;
      }
      // Recursive case
      return linearSearch(arr, index+1, item);
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int[] a = {1, 2, 3, 4, 5};
      System.out.print("Input searching item: ");
      int item = scanner.nextInt();
      int found = linearSearch(a,0,item);
      if (found==0) {
         System.out.println("Item not found.");
      }
      else{
         System.out.println("Item found");
      }
      scanner.close();
   }
}
