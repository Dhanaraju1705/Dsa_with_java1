package Sortings;
import java.util.*;

public class Selection_Sort {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) {
            System.out.println("enter the elements of the array");

            arr[i] = in.nextInt();
        }
        seletion(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void seletion(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            //find the max item of the remaining array and swap the correct index
            int last = arr.length - 1 - i;
            int maxIndex = getMaxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if (arr[max] < arr[i]) {
                max = i;

            }
        }
        return max;

 }
}
