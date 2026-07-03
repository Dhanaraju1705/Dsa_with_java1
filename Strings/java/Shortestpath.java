package Strings.java;
import java.util.*;
public class Shortestpath {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int x=0,y=0;
        System.out.println("enter the directions");

        String path= in.nextLine();
        for(int i=0;i<path.length();i++){
            char dir=path.charAt(i);
            if(dir=='n'){
                y++;
            }else if(dir=='s'){
                y--;
            }else if(dir=='e'){
                x++;
            }else{
                x--;
            }
        }
        int x2=x*x;
        int y2=y*y;
        double ans =Math.sqrt(x2+y2);
        System.out.println(ans);
    }
}
