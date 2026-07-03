package Dsa;
import java.util.*;
public class Recursion {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println(" enter the n value");
        int n=in.nextInt();
        printnumber(n);
    }
  static  void printnumber(int n){
        if(n==0){
            return;
        }
        printnumber(n-1);
      System.out.println(n);
  }
}
