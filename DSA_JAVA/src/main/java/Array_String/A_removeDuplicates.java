package Array_String;

public class A_removeDuplicates {
   public static int removeDuplicates(int[] nums) {
      if (nums.length == 0) return 0;

      int i = 0; // index of last unique element

      for (int j = 1; j < nums.length; j++) {
         if (nums[j] != nums[i]) {
            i++;
            nums[i] = nums[j];
         }
      }
      return i + 1;
   }

   public static void main(String[] args) {

         int[] arr = {0,0,1,1,1,2,2,3,3,4};
         int s = removeDuplicates(arr);

         System.out.println("k = " + s);
         for (int i = 0; i < s; i++) {
            System.out.print(arr[i] + " ");
         }
      }
}
