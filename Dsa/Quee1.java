package Dsa;
import java.util.*;
public class Quee1 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the size of queue ");
        int n=in.nextInt();
        Queue q= new Queue(n);
        for(int i=0;i<n;i++){
            int data=in.nextInt();
            q.enque(data);
        }
        q.disply();
        System.out.println("Enter the size of dequeue ");

        int m=in.nextInt();

        for(int i=0;i<m;i++){
            q.dequeue();
        }
        q.disply();
        //q.disply();
       // q. peek();
        //q.disply();
       // q. count();
    }
    static class Queue{
        Scanner in = new Scanner(System.in);
        int front=-1;
        int last=-1;
       int size ;
        int[] queue;
        Queue(int size){
            this.size=size;
            queue=new int[size];
        }
        // enquee
        void enque(int data){
            if(last == size -1){
                System.out.println("  queue overflow ");
                return;
            }
            if(front == -1){
                front =0;
            }
            queue[++last] =data;
          //  System.out.println(data + " inserted data");
        }
        // disply
        void disply()
        {
            if(front == -1 || last < front){
                System.out.println(" queue is empty");
                return;
            }
            System.out.println("Queue elements is ");
            for(int i=front;i<=last;i++){
                System.out.print( queue[i] + " ");
            }
            System.out.println();
        }
        void dequeue(){
            if(front==-1 || last< front){
                System.out.println(" queue is empty ");
                return;
            }
           System.out.println(" deleted " +  queue[front++]);
            //front++;
        }
        void peek(){
            if(front ==-1 || last <front){
                System.out.println(" queue underflow  \\ queue is empty " );
                return;
            }
            System.out.println(" peek element " + queue[front]);
        }
        void count(){
            if(front ==-1 || last <front){
                System.out.println(" queue underflow  \\ queue is empty " );
                return;
            }
            System.out.println(" total elements in queue " + (last -front+1));

        }
    }
}
