package Arrays.java;
import java.util.*;
public class Kadanes {
    public static void main(String[] agr){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int current =0;
        int maxSum=0;
        for(int i=0;i<n;i++) {
            current += arr[i];

            if (current > maxSum) {
                maxSum = current;
            }
            if (current < 0) {
                current = 0;
            }
        }
        System.out.println("maxsum "+ maxSum );
    }
}
