package recursion.serice;
import java.util.*;
public class Nto1numers {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
       int n=in.nextInt();
      int ans=fact(n);
      System.out.println(ans);
    }

    public static int fact(int n){
    if(n<2) {
        return n;
    }

    return n*fact(n-1);

}
}
