package Dsa;
import java.util.*;
public class Reverseastring {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String name=in.nextLine();
        //String rev="";
        StringBuilder rev = new StringBuilder();
        int n=name.length();
        for(int i=n-1;i>=0;i--){
           rev.append(name.charAt(i));
        }
        System.out.print(rev+" ");
    }

}
