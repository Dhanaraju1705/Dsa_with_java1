package Arrays.java;
import java.util.*;
public class Reversearray_withoutusingnewarray {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<n/2;i++){
           //if(arr.length<=0){
                int temp =arr[i];
                arr[i]=arr[n-1-i];
                arr[n-1-i]=temp;
            }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
       }
    }
}
