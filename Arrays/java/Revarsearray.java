package Arrays.java;
import java.util.*;
public class Revarsearray {
    public static void main(String[] agrs){
        Scanner in =  new Scanner(System.in);
        int revers=0;
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i =0;i<n;i++){
            arr[i]=in.nextInt();
        }
        for(int i=arr.length-1;i>=0;i--){
          System.out.print(arr[i]+" ");
        }
       // System.out.println("reverse= " + revers);
    }
}
