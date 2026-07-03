package Dsa;
import java.util.*;

public class BST {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println(" enter the root element");

        int element=in.nextInt();
        int c1,c2;
        Node1 root= new Node1(element);
        System.out.println(" root of two childers value" );

        c1=in.nextInt();
        c2=in.nextInt();
        if(c1 >=root.data){
           root.right= new Node1(c1);
            root.left = new Node1(c2);
        }
        else{
            root.right= new Node1(c2);
            root.left = new Node1(c1);

        }
        System.out.println(" enter two childers  of root left value" );

        c1=in.nextInt();
         c2=in.nextInt();

        if(c1 >=root.left.data){
            root.left.right= new Node1(c1);
            root.left.left = new Node1(c2);
        }
        else{
            root.left.right= new Node1(c2);
            root.left.left = new Node1(c1);

        }
        System.out.println(" enter two childers  of root right value" );

        c1=in.nextInt();
        c2=in.nextInt();
        if(c1 >=root.right.data){
            root.right.right= new Node1(c1);
            root.right.left = new Node1(c2);
        }
        else{
            root.right.right= new Node1(c2);
            root.right.left = new Node1(c1);

        }
        System.out.println(" root node " + root.data);
        System.out.println(" root left node " + root.left.data);
        System.out.println(" root right node " + root.right .data);
        System.out.println(" root left left node " + root.left.left.data);
        System.out.println(" root left right node " +root.left.right.data);
        System.out.println(" root right left node " + root.right.left.data);
        System.out.println(" root right right node " +root.right.right.data);


    }
}
class Node1{
    int data;
    Node1 left,right;
    Node1(int data){
        this.data=data;
    }
}
