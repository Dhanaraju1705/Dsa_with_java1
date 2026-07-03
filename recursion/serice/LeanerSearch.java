package recursion.serice;
import java.util.*;
public class LeanerSearch {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of arr");
        int n = in.nextInt();
        System.out.println("enter the target of arr");
        int tar = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("enter the elemntes of arr");
            arr[i] = in.nextInt();
        }
        System.out.println(search(arr, tar, 0));
        System.out.println(findindex(arr, tar, 0));
        System.out.println(find(arr, tar, 0));

    }

    public static boolean search(int[] arr, int target, int index) {
        if (index == arr.length) {
            return false;
        }
        return arr[index] == target || search(arr, target, index + 1);
    }

    public static int findindex(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return findindex(arr, target, index + 1);

    }

    public static int find(int[] arr, int target, int index) {
        if (index <=-1) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return findindex(arr, target, index - 1);
    }
}
