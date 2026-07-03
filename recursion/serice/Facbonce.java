package recursion.serice;
import java.util.*;
public class Facbonce {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int ans=fabo(n);
        System.out.println(ans);
    }
    public static int fabo(int n){
        if(n<2)
        {
            return n;
        }
       return fabo(n-1)+fabo(n-2);
    }
}
