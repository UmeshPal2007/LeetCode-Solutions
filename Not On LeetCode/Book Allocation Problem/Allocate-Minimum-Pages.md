# Book Allocation Problem --- Allocate Minimum Pages

## Intuition

Focus on the goal: **minimize the maximum pages assigned to one
student**.

Instead of trying every possible allocation, guess a page limit `X` and
ask:

> Can we allocate all books so that no student receives more than `X`
> pages?

Check this greedily:

-   Start with the first student.
-   Give that student consecutive books while the total stays at or
    below `X`.
-   If the next book would exceed `X`, assign it to the next student.
-   Count how many students are required.

If the allocation needs at most `m` students, `X` is feasible.
Otherwise, `X` is too small.

### Why Binary Search Works

If a limit `X` is feasible, every larger limit is also feasible:
allowing more pages cannot invalidate an existing allocation.

If `X` is impossible, every smaller limit is also impossible.

The answer therefore has a monotonic structure:

-   Too small → not possible.
-   Large enough → possible.

This lets us use **Binary Search on Answer**.

## 3. Search Space

### Lower Bound

`low = maximum value in pages[]`

At least one student must receive the book with the most pages. So the
answer cannot be smaller than the largest individual book.

### Upper Bound

`high = sum of all pages`

The total pages is a valid upper limit: one student could receive all
the books (and the remaining students, if any, can receive books when
`m <= n`).

Therefore, search in:

`[maximum book pages, total pages]`

## 4. Approach - Binary Search on Answer

1.  If there are no books, `m <= 0`, or `m > pages.length`, return `-1`.
2.  Set `low` to the largest book and `high` to the sum of all pages.
3.  While `low <= high`:
    -   Calculate `mid = low + (high - low) / 2`.
    -   Check `isPossible(pages, m, mid)`.
    -   If possible, save `mid` and search smaller: `high = mid - 1`.
    -   If impossible, search larger: `low = mid + 1`.
4.  Return the smallest feasible limit.

## 5. Complete Java Solution

This version uses `long` for totals and binary-search boundaries to
reduce integer-overflow risk.

``` java
class Solution {

    public static long findPages(int[] pages, int m) {

        int n = pages.length;

        if (n == 0 || m <= 0 || m > n) {
            return -1;
        }

        long low = 0;
        long high = 0;

        for (int page : pages) {
            low = Math.max(low, page);
            high += page;
        }

        long answer = high;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            if (isPossible(pages, m, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return answer;
    }

    private static boolean isPossible(
            int[] pages, int m, long maxPages) {

        int students = 1;
        long currentPages = 0;

        for (int page : pages) {

            if (currentPages + page <= maxPages) {
                currentPages += page;
            } else {
                students++;
                currentPages = page;

                if (students > m) {
                    return false;
                }
            }
        }

        return true;
    }
}
```

## 8. Important Concepts to Remember

-   Books must be allocated in contiguous order.
-   Every student must receive at least one book.
-   The goal is to minimize the **maximum** pages assigned to any
    student.
-   `low` is the largest single book.
-   `high` is the sum of all pages.
-   `isPossible()` uses a greedy allocation strategy.
-   If a limit is feasible, larger limits are feasible too.
-   If a limit is impossible, smaller limits are impossible too.

## 9. Pattern Recognition

Recognize this pattern when:

-   The problem asks you to minimize a maximum value or maximize a
    minimum value.
-   You can check whether a guessed answer is feasible.
-   Feasibility changes monotonically as the guessed answer changes.
-   A greedy check can validate one guessed answer efficiently.

**Pattern: Minimize the maximum → Binary Search on Answer + Greedy
Feasibility Check.**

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