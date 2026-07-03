package Arrays.java;
import java.util.*;
public class Leanersearch {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        boolean found=false;
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                System.out.println("found at index " + i);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("not found");
        }
    }

}









