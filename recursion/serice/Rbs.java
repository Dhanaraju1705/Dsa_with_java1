package recursion.serice;
import java.util.*;
public class Rbs {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int s = 0;
        int e = arr.length - 1;
        int tar=in.nextInt();
        System.out.println(search(arr,tar,0,arr.length-1));
    }
    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }
        int mid = (s + e) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[s] <= arr[mid]) {
            if (target >= arr[s] && target <= arr[mid]) {
                return search(arr, target, s, mid - 1);
            } else {
                return search(arr, target, s + 1, e);
            }
        }
        if (target <= arr[s] && target >= arr[mid]) {
            return search(arr, target, mid + 1, e);
        } else {
            return search(arr, target, s, mid - 1);
        }
    }
}