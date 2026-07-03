package Strings.java;
import java.util.*;
public class Examquestion {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        char ch=in.next().charAt(0);
        if(ch>= 'A' && ch <= 'Z'){
            System.out.println("upper case");
        }else if(ch>= 'a' &&ch <= 'z'){
            System.out.println("Lower case ");
        }else{
            System.out.println(" invalid");
        }
    }
}
