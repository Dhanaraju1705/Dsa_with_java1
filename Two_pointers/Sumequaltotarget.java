package Two_pointers;
import java.util.*;

public class Sumequaltotarget {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array");
        int n =in.nextInt();
        int[] arr= new int[n];
        System.out.println("enter the array element");
        for(int i=0;i<n;i++){

            arr[i]=in.nextInt();
        }
        int left=0;
        int right=arr.length-1;
        System.out.println("enter the target element");
        int target=in.nextInt();
        while(left<right){
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.println("found the pair "+  arr[left] +" + "+ arr[right]);
                break;
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
       System.out.println("pair is not found");
    }
}
