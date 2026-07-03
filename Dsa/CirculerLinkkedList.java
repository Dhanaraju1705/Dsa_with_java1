package Dsa;
import java.util.*;
public class CirculerLinkkedList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        cll list= new cll();
        list.insertBegin(10);
        list.insertBegin(20);
        list.diplay();
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
       list. insertPosition(25,3);
        list.diplay();


    }
   static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
  static  class cll{
    Node head=null;
    void insertBegin(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            head.next=head;
            return;

        }
        Node temp=head;
        while(temp.next != head){
            temp=temp.next;
        }
        newNode.next=head;
        temp.next=newNode;
        head=newNode;
        System.out.println( data + " insert at begining ");
    }
    void diplay(){
        if(head== null){
            System.out.println(" List is empty");
            return;
        }
        Node temp=head;
        do{
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }while(temp != head);
        System.out.println("(Head)");
    }
    void insertAtEnd(int data){
       Node newNode = new Node(data);
       if(head== null){
           head=newNode;
           newNode.next=head;
           return;
       }
       Node temp=head;
       while(temp.next != head){
           temp=temp.next;
       }
       temp.next=newNode;
       newNode.next=head;
       System.out.println(data + " insret at end");
    }
    void insertPosition(int data,int pos){
        if(pos<= 1){
            insertBegin(data);
            return;
        }if( head == null && pos >1){
            System.out.println("Invalid position");
            return;
        }
        Node temp= head;
        for(int i=1;i<pos-1;i++){
            if(temp.next != head){
                System.out.println("Invalid position");
              return;
            }
            temp=temp.next;
        }
        Node newNode= new Node(data);
        newNode.next=temp.next;
        temp.next=newNode;
        System.out.println( data + " insert at position ");
    }
    }
}
