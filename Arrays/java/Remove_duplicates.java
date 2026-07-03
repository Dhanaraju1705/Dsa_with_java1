package Arrays.java;
import java.util.*;
public class Remove_duplicates {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        Arrays.sort(arr);
      int  j=0;
        for(int i=1;i<n;i++){
                if(arr[i]!=arr[i-1]){
                    j++;
                    arr[j]=arr[i];

                }
            }

        System.out.println("After removeing duplicates ");
        for(int i=0;i<=j;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
