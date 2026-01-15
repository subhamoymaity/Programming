package org.example;

import java.util.Arrays;

public class ChangeValue{
   public static void main(String[] args) {
      // create an array
      int[] arr = {1, 3, 2, 45, 6};
      change(arr);  //pass by coppy of the value of the reference   NOT pass by reference
      System.out.println(Arrays.toString(arr));
   }

   static void change(int[] nums) {
      nums[0] = 99; // if you make a change to the object via this ref variable, same object will be changed
   }
}
