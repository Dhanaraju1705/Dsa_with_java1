package Chatgpt;
import java.util.*;
public class MovesZerosatlast {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }

        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
