package Dsa;

import java.util.Scanner;

public class SingleLinkedList {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        LinkedList list= new LinkedList();

      //  int data =in.nextInt();
       // int position=in.nextInt();
        list.insertBegin(10);
        list.insertEnd(20);
        list.insertEnd(30);
        list.insertEnd(40);
        System.out.println("Original list");
        list.display();
        list.insertBegin(45);
        list.insertAtposition(15,2);
        list.display();
        list.deleteBegin();
        list.display();
        list.deleteEnd();
        list.display();
        list.deletedPostion(3);
        list.display();
        list.search(20);
        System.out.println("Total nodes= " + list.countNode());
    }
   static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
   static class LinkedList{
        Node head=null;
        void insertBegin(int data){
            Node newNode= new Node(data);
            newNode.next=head;
            head=newNode;
            System.out.println(data + " insert begin");
        }
        void insertEnd(int data){
            Node newNode= new Node(data);
            if(head==null){
                head=newNode;
                return;
            }
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
            System.out.println(data + " insert at end");
        }
        void insertAtposition(int data,int pos){
            Node newNode=new Node( data);
            if(pos<1){
                insertBegin(data);
                return;
            }
            Node temp=head;
            for(int i=0;i<=pos-1 && temp != null;i++){
                temp=temp.next;
            }
            if(temp == null){
                System.out.println("Invalid position");
                return;
            }
            newNode.next=temp.next;
            temp.next=newNode;
            System.out.println(data + " Insert at position " + pos);
        }
        void deleteBegin(){
            if(head== null){
                System.out.println("List is empty");
                return;
            }
            System.out.println("deleted: " + head.data);
            head=head.next;
        }
        void deleteEnd(){
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            if(head.next== null){
                System.out.println("deleted: " + head.data);
                head=null;
                return;
            }
            Node temp=head;
            while(temp.next.next != null){
                temp=temp.next;
            }
            System.out.println("deleted " + temp.next.data);
            temp.next=null;
        }
        void deletedPostion(int pos){
            if(head==null){
                System.out.println("list is empty");
                return;
            }
            if(pos==1){
                deleteBegin();
                return;
            }
            Node temp= head;
            for(int i=0;i<pos-1 && temp!=null;i++){
                temp=temp.next;
            }
            if(temp.next == null){
                System.out.println("Invalid position");
                return;
            }
            System.out.println(" Delete " + temp.next.data);
            temp.next=temp.next.next;
        }
        void search(int target) {
            Node temp = head;
            int position = 1;
            while (temp != null) {
                if (temp.data == target) {
                    System.out.println("Element  found at position " + position);
                    return;
                }
                temp = temp.next;
                position++;

            }
            System.out.println("element is not fount");


        }
        int countNode(){
            int count=0;
            Node temp=head;
            while(temp != null){
                count++;
                temp=temp.next;
            }
            return count;
        }
        void display(){
            if(head == null){
                System.out.println("List is empty");
                return;
            }
            Node temp=head;
            while(temp!= null){
                System.out.print(temp.data + " -> ");
                temp =temp.next;
            }
            System.out.println("null");
        }
    }
}
