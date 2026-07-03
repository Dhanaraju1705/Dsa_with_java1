package Dsa;
import java.util.*;
public class DoubleLinkedList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LinkedList list = new LinkedList();
        list.insertBegin(10);
        list.insertEnd(20);
        list.insertEnd(30);
        list.insertEnd(40);
        list.displayForword();
       list. displayBackward();
    }
}
    class Nodes {
        int data;

        Nodes next;
        Nodes prev;

        Nodes(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
        class LinkedList {
            Nodes head = null;

            void insertBegin(int data) {
                Nodes newNode = new Nodes(data);
                if(head != null){
                    head.prev=newNode;
                    newNode.next=head;
                }
                head= newNode;
                System.out.println(data + " insert at beggining");
            }
            void insertEnd(int data){
                Nodes newNode= new Nodes(data);
                if(head == null){
                    head=newNode;
                    return;
                }
                Nodes temp= head;
                while(temp.next != null){
                    temp= temp.next;
                }
                temp.next= newNode;
                newNode.prev =temp;
                System.out.println(data + " insert at end");
            }
            void insertAtPosition(int data,int pos){
                if(pos<=1){
                    insertBegin(data);
                    return;
                }
                Nodes newNode= new Nodes(data);

                        Nodes temp =head;
                for(int i=1;i<pos-1 && temp !=null;i++){
                    temp = temp.next;
                }
                if(temp==null){
                    System.out.println(" Invalid position");
                    return;
                }
                newNode.next=temp.next;
                newNode.prev=temp;
                if(temp.next != null){
                    temp.next.prev=newNode;
                }
                temp.next= newNode;
                System.out.println(data + " insert at position" + pos);
            }
            void deleteBegin(){
                if(head== null){
                    System.out.println("List is empty");
                    return;
                }
                System.out.println("Deleted" + head.data);
                head =head.next;
                if(head != null){
                    head.prev=null;
                }
            }
            void deleteEnd(){
                if(head== null){
                    System.out.println("Deleted " + head.data);
                    return;
                }
                Nodes temp=head;
                while(temp.next !=null){
                    temp=temp.next;
                }
                System.out.println("Delete: " + temp.data);
                temp.prev.next=null;
            }
            void deleteAtPosition(int pos){
                if(head== null){
                    System.out.println("list is empty");
                    return;
                }
                if(pos==1){
                    deleteBegin();
                    return;
                }
                Nodes temp=head;
                for(int i=1;i<pos && temp != null;i++){
                    temp=temp.next;
                }
                if(temp == null){
                    System.out.println("Invalid position");
                    return;
                }
                System.out.println("delete " + temp.data);
                if(temp.next != null){
                    temp.next.prev=temp.prev;
                }
                if(temp .prev != null){
                    temp.prev.next=temp.prev;
                }
                if(temp.prev != null){
                    temp.prev.next=temp.next;
                }
            }
            void displayForword(){
                if(head == null){
                    System.out.println("List is empty");
                    return;
                }
                Nodes temp =head;
                while(temp != null){
                    System.out.print(temp.data+ " <--> ");
                    temp=temp.next;
                }
                System.out.println("Null");
            }
            void displayBackward(){
                if(head == null){
                    System.out.println("List is empty");
                }
                Nodes temp= head;
                while(temp.next.next != null){
                    temp=temp.next;
                }
                while(temp!=null){
                 System.out. print(temp.data + " <--> ");
                 temp=temp.prev;
                }
                System.out.println(" Null ");
            }
        }

