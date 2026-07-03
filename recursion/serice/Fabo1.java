package recursion.serice;
import java.util.*;
public class Fabo1 {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int ans=fabo(n);
        System.out.print(ans);
    }
    static int fabo(int n){
        if(n<0){
            System.out.println("it is a negitive number");
            return -1;
        }
        if(n<=0 || n==1){
            return n;

        }


        return (fabo(n-1)+fabo(n-2));
    }
}
