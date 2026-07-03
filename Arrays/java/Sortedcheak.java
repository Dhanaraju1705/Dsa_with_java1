package Arrays.java;
import java.util.*;
public class Sortedcheak {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++) {
            arr[i] = in.nextInt();
        }
        boolean isSorted=true;
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                isSorted = false;
            }

        }
        if(isSorted) {
            System.out.println("it is sorted array");
        }else{
            System.out.println("it is not sorted array");
        }
    }
}
