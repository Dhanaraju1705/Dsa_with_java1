package recursion.serice;
import java.util.*;
public class Sortornot {
    public static void main(String[] agrs){
        Scanner in= new Scanner(System.in);
        int n= in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
       System.out.println(sort(arr,0));
    }
   public static boolean sort(int[] arr,int index){
        if(index == arr.length-1){
            return true;
        }
        return  arr[index] < arr[index+1]&&sort(arr,index+1);
    }
}
