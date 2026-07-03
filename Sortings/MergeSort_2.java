package Sortings;
import java.util.*;
public class MergeSort_2 {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        System.out.println("Size of the array");
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("array values");
            arr[i] = in.nextInt();
        }
        divide(arr);
        System.out.println(Arrays.toString(arr) );
    }
    public static void divide(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        int mid = arr.length / 2;
        int n1 = mid;
        int n2 = arr.length - mid;
        int[] left = new int[n1];
        for (int i = 0; i < n1; i++) {
            left[i] = arr[i];
        }
        int[] right = new int[n2];
        for (int i = 0; i < n2; i++) {
            right[i] = arr[mid + i];
        }
        divide(left);
        divide(right);
        marge(arr,left,right);
    }

    public static void marge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] < right[j]) {
                arr[k] = left[i];
                i++;

            } else {
                arr[k] = right[j];
                j++;

            }
            k++;
        }
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }
}


