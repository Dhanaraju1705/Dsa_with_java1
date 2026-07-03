package Dsa;
import java.util.*;
public class N_to_1 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        reveresenu(n);
    }
    static void reveresenu(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        reveresenu(n-1);
    }
}
