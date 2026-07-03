import java.util.*;
public class Sortedornotarr {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.println(sort(arr, 0));

    }
    static boolean sort(int[] arr,int index){
        if(arr[index]==arr.length-1){
            return true;
        }
        return arr[index] < arr[index-1] && sort(arr, index+1);
    }
}
