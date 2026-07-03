package recursion.serice;
import java.util.*;
public class Mergesort {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
       /*int n= in.nextInt();
       int[] arr= new int[n];
       for(int i=0;i<n;i++)
       {
           arr[i]=in.nextInt();
       }*/
        int[] arr ={3 ,1 ,4,2,8, 4, 1};
        int[] ans= mergesort(arr);
       System.out.println(Arrays.toString(ans));
    }

    static int[] mergesort(int[] arr) {
        if (arr.length == 1) {
            return arr;
        }
        int mid = arr.length / 2;
        int[] left = mergesort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergesort(Arrays.copyOfRange(arr, mid, arr.length));
        return merge(left, right);

    }

    public static int[] merge(int[] first, int[] second) {
        int i = 0;
        int j = 0;
        int k = 0;
        int[] mix = new int[first.length + second.length];
        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                mix[k] = first[i];
                i++;
            } else {
                mix[k] = second[j];
                j++;
            }
            k++;
        }
        while (i < first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }
        while (j < second.length) {
            mix[k] = second[j];
            j++;
            k++;
        }

    return mix;
}

}
