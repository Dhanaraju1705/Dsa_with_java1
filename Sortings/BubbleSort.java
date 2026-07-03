package Sortings;
import java.util.*;

public class BubbleSort {
    public static void main(String[] agrs) {
       Scanner in = new Scanner(System.in);
       System.out.println("size of the arr");
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++) {
            System.out.println("elements of the arr");
            arr[i] = in.nextInt();
            //int[] arr = {5, 3, 6, 1, 9};
            bubble(arr);
            System.out.println(Arrays.toString(arr));
        }
    }

    static void bubble(int[] arr) {
        //run the steps n-1 times
        for (int i = 0; i < arr.length; i++) {
            //for each step maximum item will be last at respective index
            for (int j = 1; j < arr.length - i; j++) {
                //swap the elemnts when the arr value is lessthan the previous value
                if (arr[j] < arr[j-1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;

                }
            }

        }
    }
}

