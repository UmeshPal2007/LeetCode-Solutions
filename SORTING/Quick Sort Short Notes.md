# Quick Sort Algorithm

## Overview
**Quick Sort** is a sorting algorithm based on the **Divide & Conquer** paradigm. It works by selecting an element as a **pivot** and partitioning the array around it, placing the pivot in its correct sorted position.

* **Pivot:** A special element/index around which the array is sorted.
* **Partitioning:** Rearranging the array so that:
  * Elements **$\le$ pivot** are placed to the **left**.
  * Elements **$>$ pivot** (or $\ge$ depending on implementation) are placed to the **right**.
  * *Note:* The left and right subarrays do not need to be sorted yet—only positioned relative to the pivot.

---

## Core Steps of the Algorithm
1. **Choose a Pivot:** Select an element from the array.
2. **Partition the Array:** Call the non-recursive `partition(st, end)` function to place smaller elements to the left, larger to the right, and return the `pivotIndex`.
3. **Recursively Call:** Call Quick Sort on the left and right subarrays using their index bounds:
   * **Left Half:** From `st` to `pivotIndex - 1`
   * **Right Half:** From `pivotIndex + 1` to `end`
4. **Base Case:** Stop the recursion when the subarray has 1 or 0 elements (e.g., `st >= end`).

---

## Choice of Pivot
Different implementations choose the pivot differently, though the overall time/space complexity behavior remains similar across standard strategies:
* Always pick the **first** element.
* Always pick the **last** element.
* Pick a **random** element.
* Pick the **median** element of the array.

---

## Visual Example (Last Element as Pivot)
**Initial Array:** `[19, 17, 15, 12, 16, 18, 4, 11, 13]` *(Pivot = **13**)*

```text
Level 1:         [19, 17, 15, 12, 16, 18, 4, 11, (13)]
                       /          |           \
                 (<= 13)       [13]         (>= 13)
Level 2:    [7, 12, 4, (11)]              [18, 15, 19, (16)]
              /    |    \                  /    |     \
          (<=11) [11] (>=11)           (<=16) [16]  (>=16)
Level 3:  [7, (4)]      [12]            [15]       [19, (18)]
           /    \                                    /     \
         [4]    [7]                               [18]     [19]
```

---

## Complexity Analysis

| Metric | Case | Complexity | Notes |
| :--- | :--- | :--- | :--- |
| **Time Complexity** | Average Case | $O(n \log n)$ | Balanced partitions. |
| **Time Complexity** | Worst Case | $O(n^2)$ | Occurs when the smallest or largest element is always chosen as the pivot (e.g., already sorted arrays). |
| **Space Complexity** | Worst Case | $O(n^2)$ | *(As noted in your handwritten notes).* |

## Code

```java
public class QuickSort {

    // Partition Function
    // All elements Smaller than Or equal to the pivot are moved To its left, and all elements Greater are moved to its right.
    public static int partition(int[] arr, int st, int end) {
        int idx = st - 1; // idx tracks the boundary of elements smaller than or equal to the pivot.
        int pivot = arr[end]; // Choose the last element of the current subarray as the pivot.

        // Loop through the subarray from start to end-1
        for (int j = st; j < end; j++) {
            if (arr[j] <= pivot) { // Comparisions
                idx++; // Expand the region of smaller elements

                // Swap the Smaller element at 'j' with the element at 'idx'
                int temp = arr[idx];
                arr[idx] = arr[j];
                arr[j] = temp;
            }
        }

        // Places the pivot element At its Correct sorted position.
        idx++;
        int temp = arr[idx];
        arr[idx] = arr[end];
        arr[end] = temp;

        // Return the partitioning index
        return idx;
    }

    // QuickSort Function
    public static void quickSort(int[] arr, int st, int end) {
        if (st < end) { // Base case: Check if the subarray has more than one element. Because if (st = end) in that case we hava only a single element left which is naturally sorted and we dont have to do a partition there.

            int pivotIdx = partition(arr, st, end); // Calls partition - Find the pivot index that elements are correctly partitioned.
            quickSort(arr, st, pivotIdx - 1); // Recursively sort the left subarray.
            quickSort(arr, pivotIdx + 1, end); // Recursively sort the right subarray.
        }
    }

    // Driver Function
    public static void main(String[] args) {
        int[] arr = { 12, 31, 35, 8, 32, 17 }; // Unsorted array

        System.out.println("Original array : " + java.util.Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1); // Call the quicksort function on the entire array
        System.out.println("Sorted array : " + java.util.Arrays.toString(arr));
    }
}
```