package Strings.java;
import java.util.*;
public class Reverseword {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String s=in.nextLine();
        String[] word=s.split(" ");
        for(int i=word.length-1;i>=0;i--){
            System.out.print(word[i]+" ");
        }
        System.out.print("");
    }
}
