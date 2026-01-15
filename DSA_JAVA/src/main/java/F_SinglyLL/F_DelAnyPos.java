package F_SinglyLL;

public class F_DelAnyPos {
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
   public static void addEnd(Node head, int data){
      Node temp=new Node();
      temp.data=data;
      temp.link=null;
      Node ptr=head;
      while (ptr.link!=null){
         ptr=ptr.link;
      }
      ptr.link=temp;
   }
   public static void delAnyPos(Node head,int pos){
      Node previous=head;
      Node current=head;
      if(head==null){
         System.out.println("List is already empty");
      }
      else if(pos==1){
         head=current.link;
         current=null;
      }
      else {
         while(pos!=1){
            previous=current;
            current=current.link;
            pos--;
         }
         previous.link=current.link;
         current =null;
      }
   }
  public static Node delAll(Node head){
      Node temp=head;
      while(temp!=null){
         temp=temp.link;
         head=null;
         head=temp;
      }
     System.out.println("list have been empty");
      return head;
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
      delAnyPos(head,3);
      printList(head);

      head= delAll(head);
      printList(head);
   }

}
