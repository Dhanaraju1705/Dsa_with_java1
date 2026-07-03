package Arrays.java;
import java.util.*;
public class Sizeofarray {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<=n;i++){
            arr[i]=in.nextInt();

        }
        System.out.println(arr);

    }
}
