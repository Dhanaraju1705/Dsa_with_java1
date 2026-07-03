package Arrays.java;
import java.util.*;
public class optimal_second_largest {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondlargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondlargest && arr[i] != largest) {
                secondlargest = arr[i];
            }

        }
        if (secondlargest == Integer.MIN_VALUE) {
            System.out.println(" no second largest element in array" + largest);
        }else{
           System.out.println("Second largest element is = " + secondlargest);
        }

    }
 }

