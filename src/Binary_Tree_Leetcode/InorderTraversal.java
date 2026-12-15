
package Binary_Tree_Leetcode;

import java.util.*;

public class InorderTraversal {

    static class TreeNode {
        int data;
        TreeNode left, right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    static Scanner sc = new Scanner(System.in);

    static TreeNode createTree() {
        int n = sc.nextInt();

        if (n == -1) {
            return null;
        }

        TreeNode root = new TreeNode(n);

        root.left = createTree();
        root.right = createTree();

        return root;
    }

    static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    static void preorder(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    static void postorder(TreeNode root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
    static void levelorder(TreeNode root){
        if(root==null){
            return;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode temp=q.poll();
            System.out.print(temp.data+ " ");
            if(temp.left!=null){
                q.add(temp.left);
            }
            if(temp.right!=null){
                q.add(temp.right);
            }

        }

    }

    public static void main(String[] args) {

        System.out.println("Enter tree elements:");
        TreeNode root = createTree();

        int choice;

        do {
            System.out.println("\n==== BINARY TREE TRAVERSAL ====");
            System.out.println("1. INORDER TRAVERSAL");
            System.out.println("2. PREORDER TRAVERSAL");
            System.out.println("3. POSTORDER TRAVERSAL");
            System.out.println("4. LEVELORDER TRAVERSAL");
            System.out.println("5. EXIT");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Inorder: ");
                    inorder(root);
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Preorder: ");
                    preorder(root);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Postorder: ");
                    postorder(root);
                    System.out.println();
                    break;
                case 4:
                    System.out.print("level order: ");
                    levelorder(root);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;


                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
