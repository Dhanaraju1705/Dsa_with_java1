package springBoard.java;
import java.util.*;
public class SumofDigits {
    public static void main(String[] agrs ){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int sum=0;
        while(n!=0){
            int digits =n%10;
            sum+=digits;
            n=n/10;
        }
        System.out.println(sum);
    }
}
