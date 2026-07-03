package Arrays.java;
import java.util.*;
public class Revere_array {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<=n/2;i++){
            int temp =arr[i];
            arr[i]=arr[n-i-1];
            arr[n-i-1]= temp;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
