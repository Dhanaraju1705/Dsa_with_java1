package Arrays.java;
import java.util.*;
public class Sumofthearray {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("size of the array");
        int n=in.nextInt();
        int sum=0;
        int[] arr= new int[n];
        for(int i =0;i<=n;i++){
            System.out.println("elemnts of the array");
             arr[i]=in.nextInt();
             sum+=arr[i];
        }
        System.out.println(sum);
    }
}
