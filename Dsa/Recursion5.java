package Dsa;
import java.util.*;
public class Recursion5 {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        for(int i=0;i<n;i++){
            System.out.println(fabi(i));
        }
    }
    static int fabi(int n){
        if(n== 1 || n==0 ){
            return n;
        }
        return fabi(n-1) + fabi(n-2);
    }
}
