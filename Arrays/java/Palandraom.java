package Arrays.java;
import java.util.*;
public class Palandraom {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int left =0;
        int right=n-1;
        boolean isPalindrome = true;
        while(left < right){
            if( arr[left] != arr[right]){
                isPalindrome=false;
                break;
            }
            left++;
            right--;

            }
        if(isPalindrome){
            System.out.println("it is palandrom");
        }else{
            System.out.println("it is not palandrom");
        }
    }
}
