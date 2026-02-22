package C_ArrayOperation;
public class I_Rev_String {
   public static void main(String[] args) {

      String str = "blue";
      String reversed = "";   // Initialize accumulator

      for (int i = 0; i < str.length(); i++) {
         reversed = str.charAt(i) + reversed; // Update accumulator
      }
      System.out.println(reversed); // Output: eulb
   }
}
