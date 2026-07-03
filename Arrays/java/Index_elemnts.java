package Arrays.java;
import java.util.*;
public class Index_elemnts {
    public static void main(String[] agrs) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("orignal array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
            System.out.print(arr[i] + " ");

        }
        System.out.print("even index elemnts : ");
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println("odd index elemnts : ");
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
