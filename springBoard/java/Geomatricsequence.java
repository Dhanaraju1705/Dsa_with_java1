package springBoard.java;
import java.util.Scanner;
public class Geomatricsequence {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            int term = 1;

            for(int i = 1; i <= n; i++) {
                System.out.print(term);

                if(i < n) {
                    System.out.print(",");
                }

                term = term * 2;
            }
        }
    }

