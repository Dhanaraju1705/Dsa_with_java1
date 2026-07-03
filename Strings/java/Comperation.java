package Strings.java;
import java.util.*;
public class Comperation {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String str=in.nextLine();
System.out.println(compration(str));
    }
    public static String compration(String str){
        String newstr="";
        for(int i=0;i<str.length();i++){
            Integer count=0;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            newstr+=str.charAt(i);
            if(count>1){

                newstr+=count.toString();
            }
        }
        return newstr;
    }
}
