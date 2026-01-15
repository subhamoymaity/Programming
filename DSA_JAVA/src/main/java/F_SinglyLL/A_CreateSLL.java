package F_SinglyLL;

public class A_CreateSLL {
   static class Node{
      int data;
      Node link;
   }
   public static void main(String[] args){
      // Creating a new node (like malloc in C)
      Node head= new Node();
      head.data=45;
      head.link=null;

      Node current= new Node();
      current.data=46;
      current.link=null;
      head.link=current;

      Node current1= new Node();
      current1.data=47;
      current1.link=null;
      head.link.link=current1;

      //printing the data
      //Just references the existing linked list — no new memory allocated
      int count=0;
      Node temp=head;
      while(temp!=null){
         System.out.println(temp.data);
         count++;
         temp=temp.link;
      }
      System.out.println(count);
   }
}
