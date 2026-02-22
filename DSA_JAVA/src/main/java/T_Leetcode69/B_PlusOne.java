package T_Leetcode69;
//66
import java.util.Arrays;

public class B_PlusOne {
   public static int[] plusOne(int[] digits) {

      // Start from last digit
      for (int i = digits.length - 1; i >= 0; i--) {

         // If digit is less than 9, just add 1
         if (digits[i] < 9) {
            digits[i]++;
            return digits;
         }

         // If digit is 9, make it 0 and continue carry
         digits[i] = 0;
      }

      // If all digits were 9
      int[] result = new int[digits.length + 1];
      result[0] = 1;
      return result;
   }

   public static void main(String[] args) {
      int []digits={9,9,9};
      digits=plusOne(digits);
      System.out.println(Arrays.toString(digits));
   }
}

