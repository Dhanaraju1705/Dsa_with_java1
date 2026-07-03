import java.util.*;
public class Fixedwindow {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("enter the k value");
        int k=in.nextInt();

        int windowssum=0;
        for(int i=0;i<k;i++){
            windowssum+=arr[i];
        }
        int maxsum=windowssum;
        for(int i=k;i<arr.length;i++){
            windowssum = windowssum-arr[i-k]+arr[i];
            maxsum=Math.max(maxsum,windowssum);
        }
        System.out.println(maxsum);

    }
}
