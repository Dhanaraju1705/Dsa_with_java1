package stack.topgun;
import java.util.*;
public class Numberofelemtsinstack {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int count=0;

        Stack<Integer> str= new Stack<>();
        int n= in.nextInt();
        for(int i=0;i<n;i++){
            str.push(in.nextInt());
            count++;
        }

        System.out.println(count);

    }
}
