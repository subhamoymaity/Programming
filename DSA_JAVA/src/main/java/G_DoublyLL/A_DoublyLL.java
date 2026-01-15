package G_DoublyLL;

public class A_DoublyLL {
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
      Node temp=new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;

      head=temp;
      return head;
   }
   public static Node addBeg(Node head,int data){
      Node temp=new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;

      temp.next=head;
      head.prev=temp;
      head=temp;
      return head;
   }

   public static void addEnd(Node head,int data){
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
   public static void addAfterPos(Node head,int data,int pos){
      Node temp=new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;
      Node ptr=head;
      Node ptr2=null;
      while(pos!=1){
         ptr=ptr.next;
         pos--;
      }
      ptr2=ptr.next;
      ptr.next=temp;
      ptr2.prev=temp;
      temp.prev=ptr;
      temp.next=ptr2;
   }
   public static Node addBeforPos(Node head,int data,int pos){
      Node temp=new Node();
      temp.prev=null;
      temp.data=data;
      temp.next=null;
      Node ptr=head;
      Node ptr2=null;
      while(pos>2){
         ptr=ptr.next;
         pos--;
      }
//      for (int i = 1; i < pos - 1; i++) {
//         ptr = ptr.next;
//      }
      if(pos==1){
         head=addBeg(head,data);
      }
      else {
         ptr2=ptr.next;
         ptr.next=temp;
         ptr2.prev=temp;
         temp.prev=ptr;
         temp.next=ptr2;
      }
      return head;
   }


   public static void main(String[] args) {
//      Node head = new Node();
//      head.prev = null;
//      head.data = 10;
//      head.next = null;
//      addEmpty(head,12);
      Node head=null;
      head=addEmpty(head,12);
      printList(head);
      head=addBeg(head,11);
      printList(head);
      addEnd(head,13);
      printList(head);

      addAfterPos(head,22,2);
      printList(head);
      head=addBeforPos(head,25,1);
      printList(head);
   }
}
