package Two_pointers;
import java.util.*;
public class Revesedarray {
    public static  void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String s=in.nextLine();

       char[] arr=s.toCharArray();
       int n=arr.length;
       for(int i=0;i<n/2;i++){
           char temp= arr[i];
           arr[i]=arr[n-1-i];
           arr[n-1-i]=temp;
       }
           System.out.println(arr);
       }
    }

