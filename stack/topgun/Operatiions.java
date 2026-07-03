package stack.topgun;
import java.util.*;
public class Operatiions {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        Stack<Integer> stk=new Stack<>();
        stk.push(10);
        stk.push(20);
        stk.push(30);
        stk.push(40);
        stk.push(50);
        stk.pop();
        stk.pop();
       System.out.println("top elemnts " + stk.peek());
       System.out.println(stk + " ") ;
        if(stk.isEmpty()){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
        System.out.println(stk.size()) ;

    }
}
