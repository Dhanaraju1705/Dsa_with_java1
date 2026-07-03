package recursion.serice;
import java.util.*;
public class Factorial {
    public static void main(String[] agrs){
        Scanner in= new Scanner(System.in);
        System.out.println("enter the n value");
        int n=in.nextInt();
      System.out.println( fact(n));
    }
    static int fact(int n){
        if(n<=1){
            return 1;
        }
        return n* fact(n-1);
    }
}
