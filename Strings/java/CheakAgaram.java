package Strings.java;
import java.util.*;
public class CheakAgaram {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String s1=in.nextLine();
        String s2=in.nextLine();
        s1=s1.toLowerCase().replace(" ","");
        s2=s2.toLowerCase().replace(" ","");

        char[] arr1=s1.toCharArray();
        char[] arr2=s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1,arr2)){
            System.out.println("anagram");
        }else{
            System.out.println ("not anagaram");
        }
    }
}
/*Conversation
Voices rant on
not anagaram*/

