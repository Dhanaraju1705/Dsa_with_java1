package Sortings;
import java.util.*;

public class QuickSort2 {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
       // int[] arr={5,7,1,4,2};

        int n =in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
         arr[i]=in.nextInt();
        }
        quickSort(arr,0,arr.length -1);
        System.out.println(Arrays .toString(arr)) ;
    }
    static void quickSort(int[] nums,int low, int high){
        if(low>=high){
            return ;
        }
        int s=low;
        int e=high;
        int m =(s+e)/2;
        int pivot=nums[m];
        while(s<=e) {
            while (nums[s] < pivot) {
                s++;
            }
            while (nums[e] > pivot) {
                e--;
            }
            if (s <= e) {
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;
                s++;
                e--;
            }
        }
        quickSort(nums,low,e);
        quickSort(nums,s,high);
    }
}
