package Arrays.java;
import java.util.*;
public class Moveallzeroslast {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int start =0;
        int end=n-1;
        for(int i=0;i<n;i++){

            if(arr[i]==0){
              //  while(start<end) {
                    int temp = arr[i];
                    arr[i] = arr[n-1-i];
                    arr[n-1-i] = temp;
                    //start++;
                  //  end--;
                //}
            }

        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+ " ");
        }

    }
}