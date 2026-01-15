package F_SinglyLL;

public class E_DelFirst {
   static class Node{
      int data;
      Node link;
   }
   public static void printList(Node head){
      Node ptr=head;
      while(ptr!=null){
         System.out.print(ptr.data+" ");
         ptr=ptr.link;
      }
      System.out.println();
   }
   public static void addEnd(Node head,int data){
      Node temp=new Node();
      temp.data=data;
      temp.link=null;
      Node ptr=head;
      while (ptr.link!=null){
         ptr=ptr.link;
      }
      ptr.link=temp;
   }
   public static Node delFirst(Node head){
      if(head==null){
         System.out.println("linked list is empty");
      }
      Node ptr=head;
      head=head.link;
//      free(ptr);  free does not exist in java
      return head;
   }
   public static void delLast(Node head){
      if(head==null){
         System.out.println("Linked list is empty");
      }
      else if(head.link==null){
         head=null;
      }
      else {
         Node temp = head;
        Node temp2=head;
        while(temp.link!=null){
           temp2=temp;
           temp=temp.link;
        }
        temp2.link=null;
        temp=null;
      }
//      return head;
   }
   public static void delLast2(Node head){
      Node temp=head;
      while(temp.link.link!=null){
         temp=temp.link;
      }
      temp.link=null;
   }

   public static void main(String[] args){
      Node head=new Node();
      head.data=23;
      head.link=null;
      printList(head);
      addEnd(head,24);
      addEnd(head,25);
      addEnd(head,26);
      addEnd(head,27);
      printList(head);
      head=delFirst(head);
      printList(head);
      delLast(head);
      printList(head);
      delLast2(head);
      printList(head);
   }

}
