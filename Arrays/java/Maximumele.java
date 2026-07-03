package Arrays.java;
import java.util.*;
public class Maximumele {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i =0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int max=arr[0];
        for(int i=0;i<n;i++ ){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("maximum element " + max);
    }
}
