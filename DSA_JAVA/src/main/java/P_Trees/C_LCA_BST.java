package P_Trees;

public class C_LCA_BST {
   static class Node {
      int data;
      Node left, right;

      Node(int data) {
         this.data = data;
      }
   }
   // LCA in BST
   public static Node LCA (Node root, int n1, int n2) {
      if (root == null) return null;

      // If both keys are smaller → go left
      if (n1 < root.data && n2 < root.data) {
         return LCA(root.left, n1, n2);
      }
      // If both keys are greater → go right
      if (n1 > root.data && n2 > root.data) {
         return LCA(root.right, n1, n2);
      }

      // Else this node is LCA
      return root;
   }

   public static void main(String[] args) {
      Node root = new Node(20);
      root.left = new Node(10);
      root.right = new Node(30);
      root.left.left = new Node(5);
      root.left.right = new Node(15);
      root.right.left = new Node(25);
      root.right.right = new Node(35);

      int n1 = 5, n2 = 5;
      Node lca = LCA(root, n1, n2);

      if (lca != null)
         System.out.println("LCA of " + n1 + " and " + n2 + " = " + lca.data);
      else
         System.out.println("Keys not found");
   }
}

