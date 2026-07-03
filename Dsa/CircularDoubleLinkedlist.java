package Dsa;
import java.util.*;
public class CircularDoubleLinkedlist {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Cdll list = new Cdll();
   }
   static class Node{
        int data;
        Node next;
        Node prev;
    Node(int data){
            this.data= data;
            this.next=null;
            this.prev=null;
        }
   }
 static class Cdll{
        Node head= null;
        void insertBegining(int data){
            Node newNode= new Node(data);
            if(head == null){
                head= newNode;
                head.next=head;
                head.prev=head;
                return;
            }
            Node last =head.prev;
            newNode.next=head;
            newNode.prev=last;
            head.prev = newNode;
            last.next=newNode;
            System.out.println(data + " insert at beginning ");
        }

   }
}
