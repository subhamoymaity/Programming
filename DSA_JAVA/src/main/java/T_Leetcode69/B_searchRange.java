package T_Leetcode69;

import java.util.Arrays;

public class B_searchRange {

   public int[] searchRange1(int[] nums, int target) {

      int start = -1;
      int end = -1;

      for (int i = 0; i < nums.length; i++) {
         if (nums[i] == target) {
            if (start == -1) {
               start = i;   // first occurrence
            }
            end = i;         // last occurrence (keeps updating)
         }
      }

      return new int[]{start, end};
   }


   public static int[] searchRange(int[] nums, int target) {

      int first=findFirst(nums, target);
      int last=findLast(nums,target);

      return new int[]{first,last};
   }

   private static int findFirst(int [] nums, int target){
      int low=0;
      int high=nums.length-1;
      int ans=-1;

      while(low<=high){
         int mid=(low+high)/2;
         if(nums[mid]==target){
            ans=mid;
            high=mid-1;
         }
         else if(nums[mid]<target){
            low=mid+1;
         }
         else{
            high=mid-1;
         }
      }
      return ans;
   }

   private static int findLast(int [] nums, int target){
      int low=0;
      int high=nums.length-1;
      int ans=-1;

      while(low<=high){
         int mid=(low+high)/2;
         if(nums[mid]==target){
            ans=mid;
            low=mid+1;
         }
         else if(nums[mid]<target){
            low=mid+1;
         }
         else{
            high=mid-1;
         }
      }
      return ans;
   }

   public static void main(String[] args) {
      int []nums={5,7,7,8,8,10};
      int target=8;
      nums=searchRange(nums,target);
      System.out.println(Arrays.toString(nums));
   }
}
