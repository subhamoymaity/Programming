package G_DoublyLL;

public class D_DeleteList {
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
   public static void addEnd(Node head, int data){
      Node temp=new Node();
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

   public static Node delEnd(Node head){
      if(head==null){
         return null;
      }
      Node temp=head;
      Node temp2;
      while(temp.next!=null){
         temp=temp.next;
      }
      temp2=temp.prev;
      temp2.next=null;
      temp=null;
      return head;
   }
   public static Node delFirst(Node head){
      if(head==null){
         return null;
      }
      Node temp=head;
      head=head.next;
      temp=null;
      head.prev=null;
      return head;
   }
   public static Node delAnyPos(Node head,int pos){
      if(head==null){

      }
      Node temp=head;
      Node temp2=null;
      while(pos>1){
         temp=temp.next;
         pos--;
      }
      temp2=temp.prev;
      temp2.next=temp.next;
      temp.next.prev=temp2;
      return head;
   }
   public static Node reverseDLL(Node head){
      Node ptr1=head;
      Node ptr2=null;
      ptr2=ptr1.next;
      ptr1.next=null;
      ptr1.prev=ptr2;

      while(ptr2!=null){
         ptr2.prev=ptr2.next;
         ptr2.next=ptr1;
         ptr1=ptr2;
         ptr2=ptr2.prev;
      }
      head=ptr1;
      return head;
   }


   public static void main(String[] args) {
      Node head = new Node();
      head.prev = null;
      head.data = 10;
      head.next = null;
      addEnd(head,11);
      addEnd(head,12);
      addEnd(head,13);
      addEnd(head,14);
      addEnd(head,15);
      printList(head);

      head=delEnd(head);
      printList(head);
      head=delFirst(head);
      printList(head);
      head=delAnyPos(head,2);
      printList(head);
      head=reverseDLL(head);
      printList(head);
   }
}
