package recursion.serice;
import java.util.*;
public class Bubblesort {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr =new int[n];
        for (int i = 0; i < n; i++) {
          arr[i] = in.nextInt();
        }
        bubble(arr, arr.length-1,0);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr, int s, int e) {
        if (s== 0) {
            return;
        }
        if (e < s) {
            if (arr[e] > arr[e + 1]) {
                int temp = arr[e];
                arr[e] = arr[e + 1];
                arr[e + 1] = temp;
            }
            bubble(arr, s,  e+ 1);
        } else {
            bubble(arr, s-1, 0);
        }
    }
}


