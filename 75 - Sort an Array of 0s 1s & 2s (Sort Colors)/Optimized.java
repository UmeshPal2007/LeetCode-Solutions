public class Optimized {

    public static void swap(int[] nums, int i, int j) { // SWAP FUNCTION
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 0, 2, 1, 1, 0 };

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) { // 0
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) { // 1
                mid++;
            } else { // 2
                swap(nums, high, mid);
                high--;
            }
        }
        for (int a : nums) {
            System.out.print(a + " ");
        }
    }
}