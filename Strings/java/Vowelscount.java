package Strings.java;

import java.util.Scanner;

public class Vowelscount {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String name=in.nextLine();
        int count=0;
        for(int i=0;i<name.length();i++){
            char ch = Character.toLowerCase(name.charAt(i));

            if(ch== 'a' || ch== 'e' || ch== 'i' ||ch== 'o' ||ch== 'u' ){
                count++;

            }
        }
        System.out.println(count);
    }
}
