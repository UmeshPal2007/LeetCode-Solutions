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