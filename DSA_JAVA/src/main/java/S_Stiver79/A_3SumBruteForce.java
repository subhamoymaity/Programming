package S_Stiver79;

import java.util.*;

public class A_3SumBruteForce {

   public static void ThreeSum(int[] arr,int n){
      Set<List<Integer>> set =new HashSet<>();
      for(int i=0;i<n;i++){
         for(int j=i+1;j<n;j++){
            for(int k=j+1;k<n;k++){
               if(arr[i]+arr[j]+arr[k]==0){
                  List<Integer> temp = Arrays.asList(arr[i],arr[j],arr[k]);
//                  List<Integer> temp=new ArrayList<>();
//                  temp.add(arr[i])   3;
//                  temp.add(arr[j]);
//                  temp.add(arr[k]);
                  Collections.sort(temp);
                  set.add(temp);

               }
            }
         }
      }
      System.out.println(set);
   }

   public static void main(String[] args){
      int arr[]={-1,0,1,2,-1,-4};
      int n=arr.length;
      ThreeSum(arr,n);

   }
}


// complexity - O(n³)