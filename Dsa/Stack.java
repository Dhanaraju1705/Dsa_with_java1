package Dsa;
import java.util.*;
public class Stack {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
      //  System.out.println(" Enter the size of stack ");
        Stack1 s = new Stack1();
        s.push(4);
        s.push(5);
        s.push(6);
        s.display();
        s.peek();
        s.count();
        s. pop();
        s.display();



    }
    static class Stack1{
        Scanner in= new Scanner(System.in);
        int top=-1;
       int size=5;
        int[] stack= new int[size];
        //int data =in.nextInt();
        void push( int data){
            if(top==size-1){
                System.out.println("stack overflow");
                return;
            }
            stack[++top]=data;
            System.out.println(data + " inserted ");

        }
        void display(){
            if(top ==-1){
                System.out.println("Stack is empty ");
                return;
            }
            System.out.println(" Stack elements ");
            for(int i =top; i>=0;i--){
                System.out.print( stack[i] + " ");
            }
        }
        void peek()
        {
            if(top==-1){
                System.out.println(" Stack is empty ");
                return;
            }
            System.out.println(" Elemenet " + stack[top]);
        }
        void count(){
            System.out.println(" total elements " + (top + 1));
        }
        void pop(){
            if(top == -1){
                System.out.println(" stack is empty ");
                return;
            }
            System.out.println(" deletd " + stack[top]);
            top--;
        }
    }
}
