import java.util.*;
public class Cgpa_calculater {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int i= in.nextInt();
        double sum = 0;
        for(int n =1;n<=i;n++){
           double credits = in.nextDouble();
           sum = sum + credits;
        }
        double cgpa = sum/i;
        System.out.println(cgpa);
    }
    
}
