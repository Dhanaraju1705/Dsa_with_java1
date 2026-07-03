package Arrays.java;
import java.util.*;
public class Maxandmini {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=in.nextInt();
        }
        Arrays.sort(arr);
        System.out.println(" maximum element " + arr[n-1]);
        System.out.println(" minimum element " + arr[0]);
    }
}
