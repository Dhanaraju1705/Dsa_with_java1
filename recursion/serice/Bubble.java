package recursion.serice;
import java.util.*;
public class Bubble {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        bubble(arr);
        for(int i=0;i<n;i++) {
            System.out.print(arr[i] + " ");
        }

    }
    static void bubble(int[] arr){

        int n=arr.length;
        for(int i=0;i<n;i++){
            boolean swaped=false;
            for(int j=0;j<n-1-i;j++)
            if(arr[j]>arr[j+1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j+ 1] = temp;
                swaped = true;
            }
            if(!swaped) {
                break;
            }

            }



        }

    }



