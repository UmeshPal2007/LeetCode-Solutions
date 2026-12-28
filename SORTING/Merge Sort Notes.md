# Merge Sort

**Merge Sort** is a popular sorting algorithm known for its efficiency and stability. It follows the **Divide and Conquer** approach. It works by recursively dividing the input array into two halves, recursively sorting the two halves, and finally merging them back together to obtain the sorted array.

## Step-by-Step

1. **Divide:** Divide the array recursively into two halves until it can no longer be divided.
2. **Conquer:** Each subarray is sorted individually using the merge sort algorithm.
3. **Merge:** The sorted subarrays are merged back together in sorted order. The process continues until all elements from both subarrays have been merged.

## Complexity Analysis

* **Time Complexity:** $O(n \log n)$ across all scenarios (best, average, and worst cases).
* **Space Complexity:** $O(n)$, because additional space is required.

## Advantages of Merge Sort

* Consistent Performance
* Stability
* Linked List Efficiency
* Simple Implementation

## Disadvantage

* Slower than Quicksort

## Visual Example

```text
                [ 70 | 30 | 50 | 10 ]  (Unsorted Array)
                      /       \
              [ 70 | 30 ]   [ 50 | 10 ]           }
                /     \       /     \             }  Divide
(Base Case) -> [70]   [30]   [50]   [10]          }
                 \     /       \     /            }
              [ 30 | 70 ]   [ 10 | 50 ]           }  Conquer & Merge
                      \       /                   }
                [ 10 | 30 | 50 | 70 ]  (Sorted Array)
```

## Applications of Merge Sort

* Sorting large datasets. A Merge Sort variation, **Timsort**, is used in Python, Java, Android, and Swift.
* Preferred to sort non-primitive types because of its stability, which is not present in Quick Sort.
* `Collections.sort` uses Merge Sort.
* Preferred for Linked Lists.

## Merge Sort Code

```java
class Solution {

    // Helper method to print array elements
    public static void printArray(int arr[]) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void merge(int arr[], int st, int mid, int end) { // Helper function to merge two sorted halves:  arr[st -- mid] and arr[mid+1 -- end] into a single sorted array.
        int[] temp = new int[end - st + 1]; // Temporary array sized precisely

        int i = st; // Pointer for Left Half
        int j = mid + 1; // Pointer for Right Half
        int index = 0; // Pointer for temp array

        // Compare elements from both halves and copy the smaller one
        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[index++] = arr[i++]; // Place smaller left element in temp, then move both (index and i) pointers forward.
            } else {
                temp[index++] = arr[j++]; // Place smaller right element in temp, then move both (index and j) pointers forward.
            }
        }

        // Copy any remaining elements from the left half
        while (i <= mid) {
            temp[index++] = arr[i++];
        }

        // Copy any remaining elements from the right half
        while (j <= end) {
            temp[index++] = arr[j++];
        }

        // Copy elements back from temp array to the original array
        for (int idx = 0; idx < temp.length; idx++) {
            arr[st + idx] = temp[idx]; // (st + idx) shifts each element to its true index instead of overwriting arr[st] every time. If we use arr[st] only then we just overwrite a single index. 
        }
    }

    public static void mergeSort(int arr[], int st, int end) { // MergeSort (Recursive Function) divides the array into smaller sub-problems.
        if (st < end) { // Our Recursion should continue till my starting value is less than my ending value Because as soon as our start becomes equal to end that means there is a single element left (which is naturally sorted) at that time And we don't really need to divide it further and at this point We need to end our recursion. Base Condition (Case) : Ensures recursion stops.
            int mid = st + (end - st) / 2; // Finds the middle index without risking integer overflow.

            // Recursive Divide Calls
            mergeSort(arr, st, mid); // Left Half
            mergeSort(arr, mid + 1, end); // Right Half

            merge(arr, st, mid, end); // Conquer Step: Call merge() to stitch the two sorted halves back together.
        }
    }

    // Driver Code
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 0, 1, 3, 5, 7, 9};

        System.out.print("Original Array: ");
        printArray(arr);

        mergeSort(arr, 0, arr.length - 1); // Call mergeSort

        System.out.print("Sorted Array:   ");
        printArray(arr);
    }
}
```