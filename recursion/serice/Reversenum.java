package recursion.serice;
import java.util.*;
public class Reversenum {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the n value");

        int n= in.nextInt();
        int ans=revers(n,0);
        System.out.println(ans);
    }
    public static int revers(int n,int rev){
        if(n==0){
            return rev;
        }
        int rem=n%10;
        rev=rev*10+rem;
        return revers(n/10,rev);
    }
}
