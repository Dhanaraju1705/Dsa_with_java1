package Dsa;
import java.util.*;
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

     class Linkedlist {
        Node head = null;

        void insertBegin(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
          System.out.print(data + " inserted At biggin");
        }

        void disply() {
            if (head == null) {
                System.out.println("list is head");
                return;
            }
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        void insertPosition(int data, int pos) {
            if (pos <= 1) {
                insertBegin(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Invalid position");
                return;
            }
            newNode.next = temp.next;
            temp.next = newNode;

        }
    }

        class prog1 {

            public static void main(String[] args) {
                Linkedlist list = new Linkedlist();
                int element, n, pos;
                Scanner in = new Scanner(System.in);
                System.out.println("enter the n values");
                n = in.nextInt();
                System.out.println("enter " + n + " elements");
                for (int i = 0; i < n; i++) {
                    element = in.nextInt();
                    list.insertBegin(element);
                }
                list.disply();
                System.out.println("enter the position");
                pos = in.nextInt();
                System.out.println("enter the element value");
                element = in.nextInt();
                list.insertPosition(element, pos);
                list.disply();
                in.close();
            }

        }




