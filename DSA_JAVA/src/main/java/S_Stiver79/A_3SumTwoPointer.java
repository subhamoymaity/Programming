package S_Stiver79;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class A_3SumTwoPointer {
   public static void  ThreeSum(int[] arr){
      Set<List<Integer>> result = new HashSet<>();

      Arrays.sort(arr);
      int n = arr.length;
      for(int i=0;i<n-2;i++){
         // Skip duplicate values for i
         if(i>0 && arr[i]==arr[i-1]) continue;
         int j=i+1;
         int k=n-1;
         while (j<k){
            int sum=arr[i]+arr[j]+arr[k];
            if(sum<0){
               j++;
            }
            else if(sum>0){
                k--;
            }
            else {
               // Create triplet
               result.add(Arrays.asList(arr[i],arr[j],arr[k]));
               // Move left pointer forward while avoiding duplicates
               while(j<k && arr[j]==arr[j+1])  j++;

               // Move right pointer backward while avoiding duplicates
               while(j<k && arr[k]==arr[k-1])  k--;

               j++;
               k--;
            }

         }
      }
      System.out.println(result);
   }

   public static void main(String[] args){
      int arr[] = {-1, 0, 1, 2, -1, -4};
      ThreeSum(arr);
   }
}
