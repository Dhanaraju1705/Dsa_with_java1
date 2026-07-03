package Dsa;
import java.util.*;
public class Optimalireversestring {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str=in.nextLine();
        char[] arr= str.toCharArray();
        int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp =arr[left];
            arr[left]=arr[right];
            arr[right]= temp;
            left++;
            right--;
        }
        System.out.println(arr.toString());


    }
}
