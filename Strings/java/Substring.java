package Strings.java;
import java.util.*;
public class Substring {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the string");
       // String name=("hello world");
        String name=in.nextLine();
        String substring="";
        System.out.println("enter the Starting value");
        int s=in.nextInt();
        System.out.println("enter the ending value");
        int en=in.nextInt();
        for(int i=s;i<en;i++){
            substring+=name.charAt(i);
        }
        System.out.println(substring);
    }
}
