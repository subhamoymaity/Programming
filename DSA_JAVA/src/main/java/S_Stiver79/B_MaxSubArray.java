package S_Stiver79;

public class B_MaxSubArray {
   public static void MaxSubArray(int []arr){
      int n=arr.length;
      int maxSum=Integer.MIN_VALUE;
      for(int i=0;i<n;i++){
         for(int j=i;j<n;j++){
            int sum=0;
            // Calculate sum from i to j
            for(int k=i;k<=j;k++){
               sum+= arr[k];
            }
            maxSum=Math.max(maxSum,sum);
         }
      }
      System.out.println("Maximum Subarray Sum (Brute Force): " + maxSum);
   }
   public static void Kadane(int[]arr){
      int maxSum = Integer.MIN_VALUE;  // Stores the maximum subarray sum found so far
      int currentSum = 0;              // Running sum

      for (int num : arr) {
         currentSum += num;           // Add current element
         // Update maxSum
         maxSum = Math.max(maxSum, currentSum);
         // If currentSum becomes negative, reset it
         if (currentSum < 0) {
            currentSum = 0;
         }
      }

      System.out.println("Maximum Subarray Sum (Kadane’s Algorithm): " + maxSum);
   }
   public static void main(String[] args){
      int arr[]={3,-4,5,-1,7,-8};
      int n=arr.length;
      for(int i=0;i<n;i++){
         String sub="";
         for(int j=i;j<n;j++){
            sub=sub+arr[j];
            System.out.print(sub+" ");
         }
         System.out.println();
      }
      MaxSubArray(arr);

      Kadane(arr);
   }
}
