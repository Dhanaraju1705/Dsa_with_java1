package recursion.serice;
import java.util.*;
public class Triangle {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int r= in.nextInt();
        int c= in.nextInt();
        triangle(r,c);

    }
    static void triangle(int r,int c){
        if(r==0)
        {
            return;
        }
        if(c<r){

            triangle(r,c+1);
            System.out.print("*");
        }
        else{


            triangle(r-1,0);
            System.out.println();


        }
    }
}
