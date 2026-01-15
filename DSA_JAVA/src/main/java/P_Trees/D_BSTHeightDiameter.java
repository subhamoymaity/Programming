package P_Trees;
public class D_BSTHeightDiameter {

   static class Node {
      int data;
      Node left, right;

      Node(int data) {
         this.data = data;
         left = right = null;
      }
   }

   public static int height(Node root) {
      if (root == null)
         return 0;

      int left = height(root.left);
      int right = height(root.right);

      return Math.max(left, right) + 1;
   }

   public static int diameter(Node root) {
      if (root == null)
         return 0;

      int leftHeight = height(root.left);
      int rightHeight = height(root.right);

      int leftDiameter = diameter(root.left);
      int rightDiameter = diameter(root.right);

      return Math.max(leftHeight + rightHeight + 1, Math.max(leftDiameter, rightDiameter));
   }

   public static void main(String[] args) {

      Node root = new Node(5);
      root.left = new Node(3);
      root.right = new Node(7);
      root.left.left = new Node(2);
      root.left.right = new Node(4);
      root.right.left = new Node(6);
      root.right.right = new Node(8);

      System.out.println("Height of BST = " + height(root));
      System.out.println("Diameter of BST = " + diameter(root));
   }
}
