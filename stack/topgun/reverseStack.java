package stack.topgun;
import java.util.*;
public class reverseStack {
    public static void main(String[] args){
        Scanner in =  new Scanner(System.in);
        String name=in.nextLine();
        String reverse="";

        Stack<Character> str=new Stack<>();
        for(int i =0;i<name.length();i++){
            str.push(name.charAt(i));
        }
        while(!str.isEmpty()){

            reverse=reverse+str.pop();
        }
        System.out.println(reverse);
    }
}
