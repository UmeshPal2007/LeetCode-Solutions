# Sort an Array with 0s, 1s, and 2s

We have to convert this array into a sorted form, where all the zeros should come at the beginning of the array, our ones come after this, and our twos come after that too. So, our array should come to us in an eventual sorted fashion.

We will firstly discuss its brute force approach. After that, we are going to discuss its slightly optimized approach. Then finally, we will talk about its most optimal solution, which is going to be a new concept in itself.

---

## 1. Brute Force Approach

The brute force approach of this question is going to be very simple.

* **To Simply Sort:** Either we can use any sorting algorithm like merge sort, or we can use the inbuilt sort function of C++/Java that runs in $O(n \log n)$ average time.
* **Time Complexity (T.C):** $O(n \log n)$
* **Space Complexity (S.C):** $O(1)$ Constant Space

> **Note:** In this question, we are given that we need to solve this problem without using the library sort function.

```java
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
```
---

## 2. Slightly More Optimized Approach

We will try to bring our time complexity down to $O(n)$. Basically, we already know that we will have only zeros, ones, and twos in the array. Apart from this, there is no other number.

* Run a loop and store the count of our zeros, ones, and twos.
* It will be known in our final output how many zeros are to be inserted, how many ones, and how many twos are to be inserted.
* We can finish this work in a single loop. That means we have stored the count of all three; then we can start overwriting the elements in this array.
* **Time Complexity (T.C):** $O(n)$

> **Note:** Inside the question, another optimization is suggested here: can you come up with a one-pass algorithm using only constant extra space? In this optimized approach, we will take the T.C to $O(n)$ with a single-pass solution, and this is our most optimal approach.

```java
public class BetterApproach {

    public static void main(String[] args) {
        int[] nums = { 2, 0, 2, 1, 1, 0 };

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                count0++;
            } else if (nums[i] == 1) {
                count1++;
            } else
                count2++;
        }

        int idx = 0;
        for (int i = 0; i < count0; i++) {
            nums[idx++] = 0;
        }
        for (int i = 0; i < count1; i++) {
            nums[idx++] = 1;
        }
        for (int i = 0; i < count2; i++) {
            nums[idx++] = 2;
        }

        for (int a : nums) {
            System.out.print(a + " ");
        }

    }

}
```
---

## 3. Most Optimal Approach: Dutch National Flag (DNF) Algorithm

The **Dutch National Flag Algorithm** is a single-pass, in-place sorting method designed by Edsger Dijkstra.

The core intuition behind the Dutch National Flag (DNF) Algorithm is to divide an array into **four distinct regions** using **three pointers** (`low`, `mid`, and `high`) so you can sort three distinct values (like `0`, `1`, and `2`) in a single pass.

### The 4 Regions
Imagine the array as four adjacent buckets separated by three pointers:

1. **`0` $\longleftrightarrow$ `low - 1` (Sorted 0s)**
   * Everything strictly to the left of `low` is guaranteed to be `0`.
2. **`low` $\longleftrightarrow$ `mid - 1` (Sorted 1s)**
   * Everything between `low` and `mid` is guaranteed to be `1`.
3. **`mid` $\longleftrightarrow$ `high` (Unknown / Unsorted Region)**
   * These are the unsorted elements we haven't inspected yet. Our goal is to shrink this window until it disappears.
4. **`high + 1` $\longleftrightarrow$ `n - 1` (Sorted 2s)**
   * Everything strictly to the right of `high` is guaranteed to be a `2`.

```java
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
```