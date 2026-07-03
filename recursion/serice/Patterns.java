package recursion.serice;
import java.util.*;
public class Patterns {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
       int r=in.nextInt();
        triangle(r,0);
        triangle2(4,0);
      //  System.out.println("*");

    }
    static void triangle(int r, int c){
        if(r==0){
            return ;
        }if(c < r){
            System.out.print("*");
            triangle(r,c+1);
        }else{
            System.out.println();
            triangle(r-1,0);
        }
    }
    static void triangle2(int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {

            triangle2(r, c + 1);
            System.out.print("*");
        } else {

            triangle2(r - 1, 0);
            System.out.println();
        }
    }
    }
