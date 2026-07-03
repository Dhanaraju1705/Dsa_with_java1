package recursion.serice;
import java.util.*;
public class Revirsetriangel {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        triangle(4,0);
    }
    static void triangle(int r,int c){
        if(r==0)
        {
            return;
        }
        if(c<r){
            System.out.print(" * ");
            triangle(r,c+1);
        }
        else{
            System.out.println();
            triangle(r-1,0);
        }
    }
}
