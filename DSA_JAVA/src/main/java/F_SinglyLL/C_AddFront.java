package F_SinglyLL;

public class C_AddFront {
   static class Node{
      int data;
      Node link;
   }
   public static void printList(Node head){
      Node ptr=head;
      while(ptr!=null){
         System.out.print(ptr.data+" ");
        ptr= ptr.link;
      }
      System.out.println();
   }

   public static Node addFront(Node head,int data){
      Node temp=new Node();
      temp.data=data;
      temp.link=head;
      head=temp;
      return head;
   }

   public static void main(String[] args){
      Node head=new Node();
      head.data=23;
      head.link=null;

      printList(head);
      head=addFront(head,22);
      printList(head);
   }
}
