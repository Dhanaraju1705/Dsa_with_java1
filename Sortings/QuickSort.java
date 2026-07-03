package Sortings;
import java.util.*;

public class QuickSort {
    public static void main(String[] agrs){
       // Scanner in = new Scanner(System.in);
       /* System.out.println("enter the size of array");
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i =0;i<n;i++){
            System.out.println("enter the elements of array");
            arr[i] = in.nextInt();
        }*/
        int[] arr={5,4,3,2,1};
        quickSort(arr,0,arr.length-1);
       System.out.println(Arrays.toString(arr) );
    }
    public static void quickSort(int[] nums,int low,int high){
        if(low>=high){
            return;
        }
        int s=low;
        int e=high;
        int m=(low+high)/2;
        int pivot=nums[m];
        while(s<=e){
            while(nums[s]<pivot){
                s++;
            }
            while(nums[e]>pivot){
                e--;
            }
            if(s<=e){
                int temp=nums[s];
                 nums[s]=nums[e];
                 nums[e]=temp;
                 s++;
                 e--;
            }
        }
        quickSort(nums,low,e);
        quickSort(nums,s,high);
    }
}
