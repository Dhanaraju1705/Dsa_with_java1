package Arrays.java;

public class Evennumbwithzeros {
    public static void main(String[] agrs){
        int[] arr={20,45,33,23,56,78,77,234};
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                arr[i]=0;

            }
            System.out.print(arr[i] + " ");
        }
    }
}
