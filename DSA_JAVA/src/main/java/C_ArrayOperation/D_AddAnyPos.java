package C_ArrayOperation;

public class D_AddAnyPos {

   public static void addAtPos(int[] arr, int[] arr2, int size, int pos, int data) {
      int index = pos - 1; // converting 1-based to 0-based index

      int i, j;
      for (i = 0; i < index; i++) {
         arr2[i] = arr[i];
      }

      arr2[index] = data;

      for (j = index, i = index+1 ; j < size; j++, i++) {
         arr2[i] = arr[j];
      }
   }

   public static void main(String[] args) {
      int[] arr = {1, 2, 3, 4, 6, 7, 8, 9, 10, 11};
      int pos = 5;
      int data = 5;
      int size = arr.length;

      int[] arr2 = new int[size + 1]; // new array with extra space

      addAtPos(arr, arr2, size, pos, data);

      System.out.print("Updated array: ");
      for (int i = 0; i < arr2.length; i++) {
         System.out.print(arr2[i] + " ");
      }
   }
}

