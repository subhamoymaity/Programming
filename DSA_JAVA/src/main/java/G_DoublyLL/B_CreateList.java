package G_DoublyLL;

import java.util.Scanner;

public class B_CreateList {
   static class Node{
      Node prev;
      int data;
      Node next;
   }
   public static void printList(Node head){
      Node ptr=head;
      while(ptr!=null){
         System.out.print(ptr.data+" ");
         ptr=ptr.next;
      }
      System.out.println();
   }
   public static Node addEmpty(Node head,int data){
      Node temp =new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;
      head=temp;
      return head;
   }

   public static void addEnd(Node head,int data){
      Node temp =new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;
      Node ptr=head;
      while(ptr.next!=null){
         ptr=ptr.next;
      }
      ptr.next=temp;
      temp.prev=ptr;
   }

   public static Node createList(Node head){

      Scanner r =new Scanner(System.in);
      System.out.println("Enter the number of nodes");
      int n=r.nextInt();
      if(n==0){
         return head;
      }else {
         System.out.println("Enter the element for node 1 ");
         int data=r.nextInt();
         head=addEmpty(head,data);
         for(int i=1;i<n;i++){
            System.out.println("Enter the element for node "+(i+1));
             data=r.nextInt();
             addEnd(head,data);
         }
      }
      return head;
   }


   public static void main(String[] args){
      Node head=null;

      printList(head);
      head=createList(head);
      printList(head);
   }

   public static class D_DeleteList {

   }
}
