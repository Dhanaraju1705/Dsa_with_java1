package Chatgpt;
import java.util.*;
public class Conjugative {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int count=0;
        int maxcount=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i] ==1){
                count++;
                        maxcount =Math.max(maxcount,count);
            }
            else{
                count=0;
            }
        }
        System.out.println(maxcount);
    }
}
