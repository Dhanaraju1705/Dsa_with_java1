package recursion.serice;
import java.util.*;
public class Binarysearch {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int target=in.nextInt();

        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int ans=bs(arr,target,0,arr.length-1);
        System.out.println(ans);
    }
    static int bs(int[] arr,int target, int s,int e){
        if(s>e) {
            return -1;
        }

        int m=s+(e-s)/2;
        if(arr[m]== target){
            return m ;
        }
        else if(target>arr[m]){
            return bs(arr,target,m+1,e);
        }
        return bs(arr,target,s,m-1);
    }

}
