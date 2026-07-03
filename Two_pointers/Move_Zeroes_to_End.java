package Two_pointers;
import java.util.*;
public class Move_Zeroes_to_End {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
            int n= in.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i]=in.nextInt();
            }
            int j=0;
            for(int i=0;i<n;i++){
                if(arr[i]!=0){
                    int temp = arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    j++;
                }
            }
            for(int i=0;i<n;i++){
                System.out.print(arr[i] + " ");
            }
    }
}
