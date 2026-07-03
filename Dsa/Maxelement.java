package Dsa;
import java.util.*;
public class Maxelement {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the arr size");

        int n,arr[];
         n=in.nextInt();
        arr=new int[n];
        System.out.println("enter the array values");
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int max=arr[0];
        System.out.println("The maximum element of above array");
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max= arr[i];
              // break;
            }
        }
        System.out.println(max);
        int mini=arr[0];
        System.out.println("The minimum element of above array");
        for(int i=0;i<n;i++){
            if(arr[i]<mini){
                mini= arr[i];
               // break;
            }
        }
        System.out.println(mini);
    }
}
