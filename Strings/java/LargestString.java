package Strings.java;
import java.util.*;
public class LargestString {
    public static void main(String[] agrs ){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array");
        int n=in.nextInt();
        //in.nextInt();
        String[] fruits=new String[n];
        for(int i=0;i<n;i++){

            fruits[i]=in.nextLine();
        }
         String largest=fruits[0];

        for(int i=1;i<=fruits.length;i++){
            if(largest.compareTo(fruits[i]) < 0){
                largest=fruits[i];

            }
        }
        System.out.println(largest);
    }
}
