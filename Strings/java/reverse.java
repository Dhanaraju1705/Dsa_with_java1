package Strings.java;
import java.util.*;
public class reverse{
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the name");
        String name=in.nextLine();
        String rev="" ;
        for(int i=name.length()-1;i>=0;i--){
            rev+=name.charAt(i);

        }
        System.out.println("reversed " + rev);
    }
}

