package Dsa;
 import java.util.*;
public class BinarytreeEx {
    int data;
    BinarytreeEx left,right;
    BinarytreeEx(int data){
        this.data=data;
        left=right=null;
    }
}
class Tree{
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        BinarytreeEx root= new BinarytreeEx(10);
        root.left=new BinarytreeEx(20);
        root.right=new BinarytreeEx(30);
        root.left.left=new BinarytreeEx(40);
        root.left.right=new BinarytreeEx(50);
        root.right.left=new BinarytreeEx(60);
        System.out.println(" root node " + root.data);
        System.out.println(" root left node " + root.left.data);
        System.out.println(" root right node " + root.right.data);
        System.out.println(" root left left " + root.left.left.data);
        System.out.println(" root left right "  + root.left.right.data);
        System.out.println(" root right left " + root.right .left.data);
    }
}
