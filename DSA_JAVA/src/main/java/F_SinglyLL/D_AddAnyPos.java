package F_SinglyLL;

public class D_AddAnyPos {
   static class Node{
      int data;
      Node link;
   }

   public static void printList(Node head){
      Node ptr=head;
      while(ptr!=null){
         System.out.print(ptr.data+ " ");
         ptr=ptr.link;
      }
      System.out.println();
   }
   public static void addEnd(Node head,int data){
      Node ptr=head;
      Node temp=new Node();
      temp.data=data;
      temp.link=null;

      while(ptr.link!=null){
         ptr=ptr.link;
      }
      ptr.link=temp;
   }
   public static void addAnyPos(Node head,int pos,int data){
      Node ptr=head;
      Node temp=new Node();
      temp.data=data;
      temp.link=null;
      for (int i = 0; i < pos - 1 && ptr != null; i++) {
         ptr = ptr.link;
      }
      temp.link=ptr.link;
      ptr.link=temp;
   }

   public static void main(String[] args){
      Node head=new Node();
      head.data=12;
      head.link=null;
      printList(head);
      addEnd(head,13);
      addEnd(head,14);
      addEnd(head,15);
      printList(head);
      addAnyPos(head,3,47);
      printList(head);
   }
}
