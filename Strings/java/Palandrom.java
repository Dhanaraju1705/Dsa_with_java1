package Strings.java;
import java.util.*;
public class Palandrom {
        public static void main(String[] agrs){
            Scanner in = new Scanner(System.in);
            String s=in.nextLine();
            String rev="";
            for(int i =s.length()-1;i>=0;i--){
                rev=rev+s.charAt(i);
            }
            if(s.equals(rev)){
                System.out.println("palondram");

            }else{
                System.out.println("it is not palondram");
            }
        }
    }

