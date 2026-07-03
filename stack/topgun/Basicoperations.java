package stack.topgun;
import java.util.*;
public class Basicoperations {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        Stack<Integer> str=new Stack<>();
        str.push(10);

        str.push(20);
        str.push(30);
        str.push(40);
        System.out.println(str.pop());
        System.out.println(str.peek());
        System.out.println(str.isEmpty());
        System.out.println(str );



    }
}
