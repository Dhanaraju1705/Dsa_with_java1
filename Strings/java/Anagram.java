package Strings.java;
import java.util.*;
public class Anagram {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the s1 ");
        String s1 = in.nextLine();
        System.out.println("enter the s2 ");
        String s2 = in.nextLine();
        //s1 = s1.toLowerCase();
        //s2 = s2.toLowerCase();
        char[] arr1= s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("anagram");
        }else{
            System.out.println(" not anagram");
        }

    }

}
