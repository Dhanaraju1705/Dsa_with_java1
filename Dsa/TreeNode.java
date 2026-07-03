package Dsa;
import java.util.*;
public class TreeNode {
    String data;
    ArrayList<TreeNode>childern;
    TreeNode(String data){
        this.data=data;
        childern= new ArrayList<>();
    }
}
 class GeneraltreeEx{
     static void diplay(TreeNode node) {

         if (node == null)
             return;

         // Print current node
         System.out.println(node.data);

         // Print all children
         for (int i = 0; i < node.childern.size(); i++) {
             diplay(node.childern.get(i));
         }
     }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        TreeNode root = new TreeNode(" A ");
        TreeNode  b= new TreeNode(" B ");
        TreeNode c = new TreeNode(" C ");
        TreeNode d = new TreeNode(" d ");
        root.childern.add(b);
        root.childern.add(c);
        root.childern.add(d);
        b.childern.add(new TreeNode( " e "));
        b.childern.add(new TreeNode( " f "));
        b.childern.add(new TreeNode( "  g "));
        System.out.println( " Root : " + root.data);

        diplay(root);


    }
}
