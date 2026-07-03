package recursion.serice;
import java.util.*;
public class Palondram {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();

        int ans=palondram(n,0);
        System.out.println(ans);
        if(ans==n){
            System.out.println("it is palondram");
        }else {
            System.out.println("it is not palondram");


        }
    }
    public static int palondram(int n,int rev){
        if(n==0){
            return rev;
        }
        int rem =n%10;
        rev =rev*10+rem;
        return palondram(n/10,rev);


    }
}
