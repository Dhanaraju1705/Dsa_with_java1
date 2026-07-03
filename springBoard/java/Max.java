package springBoard.java;
import java.util.*;
public class Max {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
            int num1=in.nextInt();
            int num2=in.nextInt();
            int num3=in.nextInt();
            int max=Math.max(num1,Math.max(num2,num3));
            System.out.println(max);
        }
    }



