package Dsa;
import java.util.*;
public class Recursion3Sum {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        long n=in.nextInt();
        if(n<=0){
            System.out.println("please enter the positive value greater then 0");
        }
        else {
            System.out.println(sum(n));
            System.out.println(fact(n));

        }

    }
    static long sum(long n) {
        if (n==1) {
            return 1;
        }
     return n +sum(n-1);
    }
    static long fact(long n) {
        if (n==1) {
            return 1;
        }
        return n *fact(n-1);
    }
}
