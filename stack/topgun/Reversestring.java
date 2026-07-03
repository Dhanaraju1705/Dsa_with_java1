package stack.topgun;
import java.util.*;
public class Reversestring {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the name");
        String name = in.nextLine();
        String reverse="";
        Stack<Character> str= new Stack<>();
        for(int i=0;i<name.length();i++){
            str.push(name.charAt(i));

        }
        while(!str.isEmpty()){
            reverse+=str.pop();
        }
        if (name.equals(reverse)) {
            System.out.println("it is palandram");
        }else{
            System.out.println("not palondram");
        }
    }
}
