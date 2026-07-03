package Chatgpt;
import java.util.*;
public class Sortedornot {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        sort(arr);
    }
    static void sort(int[] arr){
        boolean isSorted=true;

        for(int i=0;i<arr.length-1;i++) {
            if (arr[i]>arr[i+1]){
                isSorted=false;
            }
        }
        if(isSorted){
            System.out.println("true ");
        }else{
            System.out.println("false ");
        }
    }
}
