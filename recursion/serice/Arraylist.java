package recursion.serice;
import java.util.*;
public class Arraylist {
    public static void main(String[] agrs){
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr = new int[n];
        int tar=in.nextInt();
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.println(findallindex(arr,tar,0));
    }
     static ArrayList<Integer>findallindex(int[]arr,int target,int index){
        ArrayList<Integer>List=new ArrayList<>();
        if(index==arr.length){
            return List;
        }
        if(arr[index]==target){
            List.add(index);
        }
        ArrayList<Integer>ansFromBelowcalls=findallindex(arr,target,index+1);
     List.addAll(ansFromBelowcalls);
      return List;
    }
}
