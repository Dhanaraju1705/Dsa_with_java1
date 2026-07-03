package Chatgpt;
import java.util.*;
public class Binarysearch {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int target =in.nextInt();
        int ans= search(arr,target,0,arr.length-1);
        System.out.println(ans);
    }
    public static int search(int[] arr,int target,int s,int e){
         //s=0;
         //e=arr.length-1;
         int mid = s+(e-s)/2;
         if(s>e){
             return -1;
         }
         if(arr[mid] == target){
             return mid;
         }
         else if(target >arr[mid]){
            return search(arr, target,mid+1,e);
         }
         return search(arr,target, s,mid-1);
    }
}
