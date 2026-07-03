import java.util.*;
public class Prod {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int ans =prod(n);
        System.out.println(ans);

    }
    static int prod(int n){
        if(n%10==n){
            return n;
        }
        return (n%10)* prod(n/10);
    }
}
