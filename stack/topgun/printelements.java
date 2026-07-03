package stack.topgun;
import java.util.*;
public class printelements {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        Stack<Integer> str= new Stack<>();
        for(int i=0;i<n;i++){
            str.push(in.nextInt());

        }
        System.out.println(str);
    }
}
