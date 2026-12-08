# Book Allocation Problem

## 1. Problem Statement
You are given N books, where each book has a specific number of pages represented as an array (e.g., `arr[i]` = pages in the i-th book), and M students. You must allocate all books to the M students such that the **maximum number of pages allocated to any single student is minimized**.

### Allocation Conditions (Validity Rules)
* Every book must be allocated to a student.
* Every student must receive **at least one** book.
* Allocation must be done in a **contiguous** manner.

### Output Requirements
* Return the **minimum possible value** of the maximum pages allocated to a student.
* Return `-1` if a valid assignment is not possible (for example, when there are more students than books because valid book allocation is not possible. i.e., M > N).

---

## 2. Why Binary Search on the Answer Range?
The input array of book pages is **not necessarily sorted**, so applying standard binary search directly to the book array is not that much intuitive. Instead, we can perform **binary search on the range of possible answers** (the allowed maximum pages per student):

* **Minimum Lower bound (`start`):** `0` Obviously, that value can be zero. If we don't give a single book to any student, how many pages does each student have? Zero. Now, not giving out any books definitely violates our three conditions, so it isn't a valid solution—but zero is still a possible value for the minimum number of pages a student can get.

* **Maximum Upper bound (`end`):** `sum(all pages)` (when all books are given to a single student).

Our actual Solution Will be definitely exist in the middle of this range of minimum and maximum but Some values are valid and some are invalid. Because this answer range (`start` to `end`) is naturally **sorted**, binary search can halve the search space at each step, giving a search complexity of O log(n).

---

## 3. Binary Search Logic & Pointer Updates
We will not apply our binary search On our original array, actually we will apply binary search on the range of minimum and maximum. Within this Sorted range we have to find out a valid minimum possible answer because Binary search says that if you figure out how you can half the search space at every level. Basically figure it out that the answer will either exist on the left or on the right half. If you are able to create this kind of logic then only the time complexity becomes O (log n).

Let `mid` be the candidate maximum number of pages a student is allowed to receive. We test whether `mid` is a **valid** or **invalid** limit:

* **Case 1 — `mid` is Invalid:** The `mid` is too small to allocate all books within M students under the given rules. The valid answer must lie in the **right half** of the range and will never exist In the left half.
  * Discard the left half and update `start = mid + 1`.

* **Case 2 — `mid` is Valid:** We can allocate the books without exceeding `mid` student within the allowed students, so `mid` is a possible answer. Then we try to find out an even smaller possible answer than this. To find an **even smaller** valid, search the **left half** of the range.
  * Record/keep `mid` as a candidate and update `end = mid - 1`.
* **Termination:** Stop the binary search once `start` crosses `end` (`start > end`).

---

## 4. Checking Validity of `mid` (Greedy Allocation)
To check whether a `Mid` value is Valid or invalid? 

We start allocating books by using a loop in a contiguous manner. We check how many pages we can give to any student, keeping the maximum allowed less than the maximum allowed limit. We keep giving as many pages as we can give to him. If his limit is reached, then we bring in a new student. If his limit is also reached, then we bring in a new student. And finally, we just have to check whether the number of students who have come to us are within our range or are equal to our range. If the number of students exceeds M, then it means that book allocation is not possible and this is not our possible solution.
---


```java
import java.util.*;

public class Main {

    public static int allocateBooks(List<Integer> arr, int n, int m) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        // Range of Possible Answers
        int start = 0;
        int end = sum;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(isValid (arr, n, m, mid)) {
                end = mid-1;
            } else {

            }

        }
    }

    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(2, 1, 3, 4);
        int n = 4, m = 2;

        System.out.println(allocateBooks(arr, n, m));
    }
}
```