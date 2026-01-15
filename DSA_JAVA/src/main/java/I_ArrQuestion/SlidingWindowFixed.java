package I_ArrQuestion;

public class SlidingWindowFixed {

   public static int maxSum(int[] arr, int k) {

      int windowSum = 0;
      int maxSum = Integer.MIN_VALUE;

      // first window
      for (int i = 0; i < k; i++) {
         windowSum += arr[i];
      }

      maxSum = windowSum;

      // slide the window
      for (int i = k; i < arr.length; i++) {
         windowSum += arr[i] - arr[i - k];   // add new / remove old
         maxSum = Math.max(maxSum, windowSum);
      }
      return maxSum;
   }

   public static void main(String[] args) {
      int[] arr = {2, 3, 5, 2, 9, 7, 1};
      int k = 3;

      System.out.println("Max Sum = " + maxSum(arr, k));
   }
}

