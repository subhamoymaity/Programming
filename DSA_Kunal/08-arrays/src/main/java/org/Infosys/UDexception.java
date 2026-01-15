package org.Infosys;

public class UDexception {

   public static class InvalidAgeException extends Exception {
      public InvalidAgeException(String message) {
         super(message);
      }
   }
   public static void checkAge(int age) throws InvalidAgeException {
      if (age < 18) {
         throw new InvalidAgeException("Age must be 18 or above!");
      }
      System.out.println("Valid age, access granted.");
   }

   public static void main(String[] args) {
      try {
         checkAge(15); // gives exception
      }
      catch (InvalidAgeException e) {
         System.out.println("Custom Exception: " + e.getMessage());
      }

   }
}
