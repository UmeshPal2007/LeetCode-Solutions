
// BRUTEFORCE APPROACH
import java.util.Arrays;

public class BRUTEFORCE {
    static void sort012(int[] nums) {
        Arrays.sort(nums);
    }

    public static void main(String[] args) {
        int[] nums = { 2, 0, 2, 1, 1, 0 };
        sort012(nums);
        for (int a : nums) {
            System.out.print(a + " ");
        }
    }
}