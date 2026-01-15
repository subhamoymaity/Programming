package H_Stack_Queue;

import java.util.Scanner;

public class A_Stack_Arr {

   static class Stack{
      int size;
      int top;
      int []arr;

      public Stack(int size) {
         this.size = size;
         this.top = -1;
         arr=new int[size];
      }

      boolean isEmpty(){
         return top==-1;
      }

       boolean isFull(){
         return top==size-1;
      }
      void push(int data){
         if(isFull()){
            System.out.println("array is full , can't  push.");
         }
         else {
            top++;
            arr[top]=data;
            System.out.println(data+" Pushed onto the data.");
         }
      }

      int pop(){
         if(isEmpty()){
            System.out.println("Stack is Empty . can't pop");
            return -1;
         }
         else {
            top--;
            return arr[top];
         }
      }
      int peek(){
         if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
         }
         else {
            return arr[top];
         }
      }
      void display(){
         if (isEmpty()){
            System.out.println("Stack is empty");
            return;
         }
         System.out.println("Stack elements..");
         for(int i=0;i<=top;i++){
            System.out.print(arr[i]+" ");
         }
         System.out.println();
      }
   }


   public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the size of array");
      int size=sc.nextInt();

      Stack s=new Stack(size);

      while (true){
         System.out.println("\n1. Push\n2. Pop\n3. Peek\n4. Display\n5. Exit");
         System.out.print("Enter your choice: ");
         int choice=sc.nextInt();

         switch(choice){
            case 1:
               if(!s.isFull()){
                  System.out.print("Enter the data to push");
                  int data=sc.nextInt();
                  s.push(data);
               }
               else {
                  System.out.println("Stack is full");
               }
               break;
            case 2:
                  s.pop();
                  System.out.println("Element poped");
               break;

            case 3:
               int  topVal=s.peek();
               if (topVal!=-1){
                  System.out.println("Top element is "+topVal);
               }
               break;

            case 4:
               s.display();
               break;

            case 5:
               System.out.println("Existing....");
               return;

            default:
               System.out.println("Invalid choice ! Try again...");
         }
      }
   }

}
