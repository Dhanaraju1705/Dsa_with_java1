package Arrays.java;
import java.util.*;
public class Secondlargest {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the array size");
        int n= in.nextInt();
        int[] arr= new int[n];
        System.out.println("enter the array values");
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();

        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            //if(arr.length!=0){
                System.out.print("second lagest element in array " + arr[arr.length-2]);
                break;
            //}
        }
    }
}
