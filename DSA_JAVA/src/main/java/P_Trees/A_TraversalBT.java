package P_Trees;

public class A_TraversalBT {
   static class Node {
      int data;
      Node left;
      Node right;

      public Node(int data) {
         this.data = data;
         this.left = null;
         this.right = null;
      }
   }
   public static  void preorder(Node root){
      if(root!=null){
         System.out.print(root.data+" ");
         preorder(root.left);
         preorder(root.right);
      }
   }
   public static void postorder(Node root) {
      if (root != null) {
         postorder(root.left);
         postorder(root.right);
         System.out.print(root.data + " ");
      }
   }
   public static void inorder(Node root) {
      if (root != null) {
         inorder(root.left);
         System.out.print(root.data + " ");
         inorder(root.right);
      }
   }

   public  static void main(String[] args){
      Node p = new Node(4);
      Node p1=new Node(1);
      Node p2=new Node (6);
      Node p3=new Node (5);
      Node p4=new Node (2);

      /*
                Tree looks like:
                        4
                       / \
                      1   6
                     / \
                    5   2
         */
      p.left=p1;
      p.right=p2;
      p1.left=p3;
      p1.right=p4;

      System.out.println("PreeOrder");
      preorder(p);

      System.out.print("\nPostorder: ");
      postorder(p);

      System.out.print("\nInorder: ");
      inorder(p);
   }
}
