package Linkedlist.java;
import java.util.*;
public class Inbuilt {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        LinkedList<Integer> ll= new LinkedList<>();
        ll.add(10);
        ll.add(20);
        ll.add(30);
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);



    }
}
