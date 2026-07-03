package Strings.java;
import java.util.*;
public class Palndromlineartimecomplexty {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the str");
        String str=in.nextLine();
        System.out.println(ispalandram(str));
    }
    public static Boolean ispalandram(String str){
        int n=str.length();
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i)!=str.charAt(n-1-i)){
                return false;
            }
        }
        return true;
    }
}
