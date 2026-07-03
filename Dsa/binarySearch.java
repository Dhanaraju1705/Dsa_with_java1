package Dsa;
import java.util.*;
public class binarySearch {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        System.out.println(" enter the size of array");
        int n, arr[];
        n = in.nextInt();
        arr = new int[n];
        System.out.println(" enter the array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println(" enter the target of array");
        int target =in.nextInt();
        int ans= bs(arr,0,arr.length,target);
        System.out.println(ans);
    }

    public static int bs(int[] arr, int s, int e,int target) {
        //s = 0;
      //  e = arr.length - 1;
        //int target = in.nextInt();
        int mid = s + (e - s) / 2;
        if(s>e){
            return -1;
        }
        if (arr[mid] == target) {
            return mid;

        } else if (target > arr[mid]) {
            return bs(arr, mid+1, e,target);
        }
        return bs(arr,s,mid-1,target);
    }
}
