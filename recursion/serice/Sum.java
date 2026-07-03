package recursion.serice;
import java.util.*;
public class Sum {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the n value");
        int n= in.nextInt();
        int ans=sumofdigit(n);
        System.out.println(ans);
    }
    static int sumofdigit(int n){
        if(n==0){
            return 0;
        }
        return (n%10)+sumofdigit(n/10);
    }
}
