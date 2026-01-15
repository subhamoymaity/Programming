package H_Stack_Queue;

public class B_Stack_LL {

   static class Node{
      int data;
      Node next;
   }
   private Node top;

   B_Stack_LL() {
      this.top = null;
   }

   public void push(int data) {
      Node temp = new Node();
      temp.data = data;
      temp.next = top; // Link new node to previous top
      top = temp; // Update top
      System.out.println(data + " pushed to stack");
   }
   public void pop() {
      if (top == null) {
         System.out.println("Stack Underflow");
         return;
      }
      System.out.println(top.data + " popped from stack");
      top = top.next; // Move top to next node
   }
   public void peek() {
      if (top == null) {
         System.out.println("Stack is empty");
         return;
      }
      System.out.println("Top element: " + top.data);
   }

   public void display() {
      if (top == null) {
         System.out.println("Stack is empty");
         return;
      }
      System.out.print("Stack elements: ");
      Node temp = top;
      while (temp != null) {
         System.out.print(temp.data + " ");
         temp = temp.next;
      }
      System.out.println();
   }

   public boolean isEmpty() {
      return top == null;
   }

   public static void main(String [] args){
      B_Stack_LL stack =new B_Stack_LL();
      stack.push(10);
      stack.push(20);
      stack.push(30);
      stack.display();

      stack.peek();

      stack.pop();
      stack.display();

      stack.pop();
      stack.pop();
      stack.pop(); // Extra pop to show underflow

      System.out.println("Is stack empty? " + stack.isEmpty());
   }
}
