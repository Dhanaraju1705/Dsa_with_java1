package Arrays.java;
import java.util.*;
public class Minimumofthearray {
        public static void main(String[] agrs){
            Scanner in = new Scanner(System.in);
            System.out.println("size of the array");

            int n= in.nextInt();
            int[] arr=new int[n];
            System.out.println("elemts of array");
            for(int i=0;i<n;i++) {
                arr[i] = in.nextInt();
            }
            int mini=arr[0];

            for(int i=1;i<n;i++){
                if(arr[i]<mini){
                    mini = arr[i];
                }
            }
            System.out.println("Smallest= " +mini);
        }
    }


