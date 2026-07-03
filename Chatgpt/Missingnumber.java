package Chatgpt;
import java.util.*;
public class Missingnumber {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }

       int  expetedsum =(n*(n+1)/2);
        int actualsum=0;
        for(int i=0;i<n;i++){
            actualsum+=arr[i];
        }
        int missing= expetedsum - actualsum;
        System.out.println(missing);
    }
}
