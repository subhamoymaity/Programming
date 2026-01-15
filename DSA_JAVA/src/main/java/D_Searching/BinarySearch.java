package D_Searching;

import java.util.Scanner;

public class BinarySearch {
   public static void main(String[] args) {
      int[] a = {3, 5, 7, 8, 9};
      int lr = 0, up = a.length - 1, f = 0, mid;
      Scanner scanner = new Scanner(System.in);
      System.out.print("Input the searching item: ");
      int item = scanner.nextInt();
      while (lr <= up) {
         mid = (lr+up) / 2;
         if (a[mid] == item) {
            f = 1;
            System.out.println("Item " + item + " found at index " + mid);
            break;
         } else if (a[mid] < item) {
            lr = mid + 1;
         } else {
            up = mid - 1;
         }
      }
      if (f == 0) {
         System.out.println("Item not found");
      }
      scanner.close();
   }
}