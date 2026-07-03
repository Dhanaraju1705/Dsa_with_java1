package Dsa;
import java.util.*;
public class linearSearch {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println(" enter the size of array");
        int n,arr[],target;
         n=in.nextInt();
        arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.println(" enter the target of array");
        target=in.nextInt();
        boolean tag=false;
        for(int i=0;i<n;i++){
            if(arr[i]== target){
                tag=true;
                break;
            }
        }
        if(tag== true){
            System.out.println("the element is found in above array " + tag);
        }else{
            System.out.println("the element is  not found in above array " + tag);
        }
    }
}
