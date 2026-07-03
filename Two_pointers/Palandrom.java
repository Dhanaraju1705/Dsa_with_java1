package Two_pointers;
import java.util.*;
public class Palandrom {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        String s =in.nextLine();
        int n=s.length();
        boolean isPalandrom=true;
        for(int i=0;i<n/2;i++){
            if(s.charAt(i)!=s.charAt(n-1-i)){
                isPalandrom=false;
                break;
            }
        }
        if(isPalandrom) {
            System.out.println("it is palandrom");
        }else{
            System.out.println("it is not palandrom");
        }
    }
}
