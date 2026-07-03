package Chatgpt;
import java.util.*;
public class Reversearr {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int i = 0, j = n - 1;
        while (i < j){
            int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;
    }
        for(int k=0;k<n;k++){
            System.out.print(arr[k] +" ");
        }
    }
}
