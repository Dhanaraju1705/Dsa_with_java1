package Dsa;
import java.util.*;
public class palondram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //String name=in.nextLine();
        String word = in.nextLine();
        if (optimal(word)) {
            System.out.println("it is palandrom");
        } else {
            System.out.println("it is not palandram");
        }
    }

    public static boolean optimal(String word) {
        int i = 0;
        //   boolean ans = true;
        int j = word.length() - 1;
        while (i < j) {
            if (word.charAt(i) != word.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}



