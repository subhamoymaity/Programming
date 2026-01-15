package E_Sorting;

import java.util.Scanner;

public class E_MergeSort {

   static int[] a = new int[100];
   static int[] b = new int[100];

   // Print array
   static void printArray(int[] a, int n) {
      for (int i = 0; i < n; i++) {
         System.out.print(a[i] + "  ");
      }
      System.out.println();
   }

   // Merge function
   static void merge(int low, int mid, int high) {
      int i = low;
      int j = mid + 1;
      int k = low;

      while (i <= mid && j <= high) {
         if (a[i] < a[j]) {
            b[k] = a[i];
            i++;
         } else {
            b[k] = a[j];
            j++;
         }
         k++;
      }

      while (i <= mid) {
         b[k] = a[i];
         i++;
         k++;
      }

      while (j <= high) {
         b[k] = a[j];
         j++;
         k++;
      }

      for (k = low; k <= high; k++) {
         a[k] = b[k];
      }
   }

   // Merge Sort function
   static void mergeSort(int low, int high) {
      if (low < high) {
         int mid = (low + high) / 2;
         mergeSort(low, mid);
         mergeSort(mid + 1, high);
         merge(low, mid, high);
      }
   }

   // Main method
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter the size of the array: ");
      int n = sc.nextInt();

      System.out.println("Enter the array elements:");
      for (int i = 0; i < n; i++) {
         a[i] = sc.nextInt();
      }
      System.out.println("\nThe original array elements:");
      printArray(a, n);

      mergeSort(0, n - 1);

      System.out.println("Array in sorted order:");
      printArray(a, n);
      sc.close();
   }
}
