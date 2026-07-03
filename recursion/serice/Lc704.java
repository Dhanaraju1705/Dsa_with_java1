package recursion.serice;
import java.util.*;

public class Lc704 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int[] nums = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = in.nextInt();
        }

        int target = in.nextInt();

        int ans = help(nums, target, 0, nums.length - 1);

        System.out.println(ans);
    }

    public static int help(int[] nums, int target, int s, int e) {

        if(s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;

        if(target == nums[m]) {
            return m;
        }
        else if(target > nums[m]) {
            return help(nums, target, m + 1, e);
        }

        return help(nums, target, s, m - 1);
    }
}