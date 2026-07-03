package recursion.serice;
import java.util.*;
public class Sumofdigit {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the n value");
        int n=in.nextInt();
        int ans=sum(n);
        System.out.println(ans);
    }
    public static int sum(int n){
        if(n==0){
            return 1;
        }
        return sum(n/10)*(n%10);
    }
}
