package Chatgpt;
import java.util.*;
public class Secondlargest {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        secondlargest(arr);
    }
    static void secondlargest(int[] arr){
        if(arr.length<2) {
            System.out.println("there are no secondlargest elements");
            return ;
        }
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){


            if(arr[i]>largest){
                secondlargest= largest;
                largest=arr[i];
            }
            else if(arr[i] > secondlargest && arr[i] != largest){
                secondlargest=arr[i];
            }
        }
        System.out.println(secondlargest);

    }
}
