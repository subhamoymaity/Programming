package H_Stack_Queue;
import java.util.Scanner;

public class GlobalStack {
   static int[] stack = new int[5]; // global array
   static int top = -1;             // global top pointer
   static Scanner sc = new Scanner(System.in);

   public static void push() {
      if (top == 5 - 1) {
         System.out.println("S11tack is full.");
      } else {
         System.out.print("Push the element for stack: ");
         int item = sc.nextInt();
         top = top + 1;
         stack[top] = item;
      }
   }

   public static void pop() {
      if (top == -1) {
         System.out.println("Stack is Empty.");
      } else {
         System.out.println("Pop the element from stack: " + stack[top]);
         top = top - 1;
      }
   }

   public static void show() {
      if (top == -1) {
         System.out.println("Stack is Empty.");
      } else {
         System.out.println("Stack elements are:");
         for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + "  ");
         }
         System.out.println();
      }
   }

   public static void main(String[] args) {
      int ch;
      System.out.println("1. push");
      System.out.println("2. pop");
      System.out.println("3. show");
      System.out.println("4. Exit");

      while (true) {
         System.out.print("Enter choice: ");
         ch = sc.nextInt();

         switch (ch) {
            case 1 -> push();
            case 2 -> pop();
            case 3 -> show();
            case 4 -> System.exit(0);
            default -> System.out.println("Invalid option.");
         }
      }
   }
}
