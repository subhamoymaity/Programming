package E_Sorting;

public class B_RemoveElement {
   public static int removeElement(int[] nums, int val) {
      int k = 0;

      for (int i = 0; i < nums.length; i++) {
         if (nums[i] != val) {
            nums[k] = nums[i];
            k++;
         }
      }

      return k;
   }
   public static void main(String[] args) {
      int [] arr={0,1,2,2,3,0,4,2};
      int val=2;
      int k=removeElement(arr,val);
      System.out.println(k);
   }
}
