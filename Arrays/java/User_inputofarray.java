package Arrays.java;
import java.util.*;
public class User_inputofarray {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++) {
            arr[i] = in.nextInt();
            System.out.print(arr[i] + " ");
        }


    }
}
