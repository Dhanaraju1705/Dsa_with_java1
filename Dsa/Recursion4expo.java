package Dsa;
import java.util.*;

public class Recursion4expo {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println(" enter the base value" );

        int base=in.nextInt();
        System.out.println(" enter the expo value" );

        int expo=in.nextInt();
       System.out.println( power(base,expo));
    }
    static int power(int base,int expo){
        if(expo ==0){
            return 1;
        }
        return base* power(base,expo-1);

    }
}
