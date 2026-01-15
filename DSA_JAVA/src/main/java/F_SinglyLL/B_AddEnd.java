package F_SinglyLL;

public class B_AddEnd {
   static class  Node{
      int data;
      Node link;
   }
   public static void printData(Node head){
      Node ptr=head;
      while(ptr!=null){
         System.out.print(ptr.data+" ");
         ptr=ptr.link;
      }
      System.out.println();
   }
   public static void addEnd(Node head,int data){
      Node ptr;
      Node temp=new Node();
      temp.data=data;
      temp.link=null;
      ptr=head;
      while(ptr.link!=null){
         ptr=ptr.link;
      }
      ptr.link=temp;
   }

   public static void main(String[] args){
      Node head=new Node();
      head.data=42;
      head.link=null;

      Node current=new Node();
      current.data=43;
      current.link=null;
      head.link=current;
      printData(head);
      addEnd(head,44);
      printData(head);

   }

}
