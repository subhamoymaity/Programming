package F_SinglyLL;

public class K_ReverseSLL {
   static class Node {
      int data;
      Node link;
   }

   public static void printList(Node head) {
      Node ptr = head;
      while (ptr != null) {
         System.out.print(ptr.data + " ");
         ptr = ptr.link;
      }
      System.out.println();
   }

   public static void addEnd(Node head, int data) {
      Node temp = new Node();
      temp.data = data;
      temp.link = null;
      Node ptr = head;
      while (ptr.link != null) {
         ptr = ptr.link;
      }
      ptr.link = temp;
   }
   public static Node reverseLL(Node head){
      Node prev=null;
      Node next=null;
      while(head!=null){
         next=head.link;
         head.link=prev;
         prev=head;
         head=next;
      }
      head=prev;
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
         head =reverseLL(head);
         printList(head);

      }

   }


