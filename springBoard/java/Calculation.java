package springBoard.java;
import java.util.*;
public class Calculation {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        if (a == 7) {
            System.out.println(b * c);
        } else if (b == 7) {
            System.out.println(c);
        } else if (c == 7) {
            System.out.println(-1);
        } else {
            System.out.println(a * b * c);
        }
    }
}
