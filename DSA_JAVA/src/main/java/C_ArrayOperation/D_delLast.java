package C_ArrayOperation;

public class D_delLast {
   public static void main(String[] args) {
      int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
      int size = arr.length;

      size = size - 1;

      System.out.print("Updated array: ");
      for (int i = 0; i < size; i++) {
         System.out.print(arr[i] + " ");
      }
   }
}