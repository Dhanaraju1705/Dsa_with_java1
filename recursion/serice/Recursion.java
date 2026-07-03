package recursion.serice;
import java.util.*;
public class Recursion {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
                print(1);
    }
    public static void print(int n){
        if(n>10){
            return ;

        }
        System.out.println(n);
                print(n+1);

    }
}

