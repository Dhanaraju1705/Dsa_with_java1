package Arrays.java;
import java.util.*;
public class Evenandoddcount {
    public static void main(String[] agrs){
        Scanner in =new Scanner(System.in);
        int even=0;
        int odd=0;
        System.out.println("size of array");
        int n= in.nextInt();
        int[] arr=new int[n];
        System.out.println("elemnts of array");
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
            if(arr[i]<=0){
                odd++;
            }else if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }

        }
        System.out.println("Even= " + even);
        System.out.println("odd= " + odd);
    }
}
