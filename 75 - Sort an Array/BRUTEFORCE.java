
// BRUTEFORCE APPROACH
import java.util.Arrays;

public class BRUTEFORCE {
    static void sort012(int[] arr) {
        Arrays.sort(arr);
    }

    public static void main(String[] args) {
        int[] arr = { 2, 0, 2, 1, 1, 0 };
        sort012(arr);
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }
}