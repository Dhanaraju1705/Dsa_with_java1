package Dsa;
import java.util.*;
public class SingleLL1 {
  public  static void main(String[] args) {
      Scanner in= new Scanner(System.in);
      LL list=new LL();
      System.out.println(" number of elements is inserted ");
      int n=in.nextInt();
      for(int i=0;i<n;i++){
          int data=in.nextInt();
          list.insertBegin(data);
      }
      list.display();

      System.out.print("number of elements will be deleted at begining ");
      int m=in.nextInt();
      for(int i=0;i<m;i++){
         list.deleteBegin();
      }
      list.display();


      //list.insertAtEnd(20);
     // list.insertAtEnd(30);
      //list.display();
     // list.insertAtPositin(50,3);
     // list.display();
   //   list.deleteBegin();
      //list.display();

    }
  static  class Node{
      int data;
      Node next;
      Node(int data){
          this.data=data;
          this.next=null;
      }
    }
   static  class LL{
      Node head=null;
      void insertBegin(int data){
          Node newNode= new Node(data) ;
              newNode.next=head;
              head=newNode;
          System.out.println(data + " inserting at begin ");

      }
      void insertAtEnd(int data){

          if(head==null){
           insertBegin(120);
           return;
          }
          Node newNode = new Node(data);
          Node temp=head;
          while(temp.next != null){
              temp=temp.next;
          }
          temp.next=newNode;
          System.out.println(data + " Inserted at end");
      }
      void insertAtPositin(int data,int pos){
          if(head== null){
              insertBegin(data);
              return;
          }
          Node temp=head;

          if(temp==null){
              System.out.println(" invalid position ");
              return;
          }
          Node newNode=new Node(data);
          for(int i=0;i<pos-1 && temp != null;i++){
              temp=temp.next;
          }
          temp.next= newNode.next;
          temp.next=newNode;
          System.out.println(data + " insert at position " + pos);
      }
      void display(){
          if(head== null){
              System.out.println("the list is empty");
              return;
          }
          Node temp=head;
          while(temp!=null){
              System.out.print(temp.data + " --> ");
              temp=temp.next;
          }
          System.out.println(" Null ");
      }
      void deleteBegin(){
          if(head== null){
              System.out.println("list is empty");
              return;
          }
          System.out.println(head.data +" delete at begining ");
          head=head.next;
      }

    }
}
