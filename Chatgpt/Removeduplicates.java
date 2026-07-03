package Chatgpt;
import java.util.*;
public class Removeduplicates {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for (int i=0;i<n;i++){
          arr[i]=in.nextInt();
        }
        int i=0;
        for (int j=1;j<n;j++){
            if(arr[j] != arr[j-1]){
                i++;
                arr[i]=arr[j];

            }
        }
        for(int j=0;j<=i;j++) {
            System.out.print(arr[j] + " ");
        }
        }
    }

