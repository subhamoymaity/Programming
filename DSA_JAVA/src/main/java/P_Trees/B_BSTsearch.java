package P_Trees;

import java.util.Scanner;

public class B_BSTsearch {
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

   public static void preorder(Node root){
      if(root != null){
         System.out.print(root.data + " ");
         preorder(root.left);
         preorder(root.right);
      }
   }

   public static Node search(Node root, int key){
      if(root == null){
         return null;
      }
      if(key == root.data){
         return root;
      }
      else if(key < root.data){
         return search(root.left, key);
      }
      else {
         return search(root.right, key);
      }
   }

   public static void main(String[] args){

      Node p = new Node(5);
      Node p1 = new Node(3);
      Node p2 = new Node(6);
      Node p3 = new Node(1);
      Node p4 = new Node(4);

      /*
            5
           / \
          3   6
         / \
        1   4
      */

      p.left = p1;
      p.right = p2;
      p1.left = p3;
      p1.right = p4;

      System.out.println("PreOrder:");
      preorder(p);

      System.out.print("\nEnter the data to search: ");
      Scanner s = new Scanner(System.in);
      int key = s.nextInt();

      Node result = search(p, key);

      if(result != null){
         System.out.println("Found: " + result.data);
      }
      else {
         System.out.println("No data found.");
      }
   }
}
