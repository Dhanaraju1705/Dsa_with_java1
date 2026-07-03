package Dsa;

public class BinaryTree {
    public static void main(String args[]) {

        BinaryTree tree = new BinaryTree();

        tree.root = new Node(10);
        tree.root.left = new Node(20);
        tree.root.right = new Node(30);
        tree.root.left.left = new Node(40);
        tree.root.left.right = new Node(50);
        System.out.println(" root node " + tree.root.data);
        System.out.println(" root left node " + tree.root.left.data);
        System.out.println(" root right node " + tree.root.right .data);
        System.out.println(" root left left node " + tree.root.left.left.data);
        System.out.println(" root left right node " + tree.root.left.right.data);

        System.out.println(" \nPreorder");
        tree.preorder(tree.root);

        System.out.println("\nInorder");
        tree.inorder(tree.root);

        System.out.println("\nPostorder");
        tree.postorder(tree.root);
    }
  static  class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

        Node root;

        void preorder(Node node) {
            if (node == null)
                return;

            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }

        void inorder(Node node) {
            if (node == null)
                return;

            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }

        void postorder(Node node) {
            if (node == null)
                return;

            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }



