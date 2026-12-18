# Painter's Partition Problem

## 1. Problem Statement
You are given N boards with lengths represented as an array and M painters. Each painter takes **1 unit of time** to paint **1 unit of board**.

* **Goal:** Find the **minimum time** required to paint all boards.
* **Constraint:** Any painter can only paint **contiguous** sections of boards.

---

## 2. Why Not Direct Binary Search on the Array?
Binary search is not going to be most intuitive approach Because
the input array of board lengths is not guaranteed to be sorted, so applying binary search directly to the array is not intuitive. Assigning all boards to a single painter leaves other painters idle Because we have one painter who is not assigned any job while a single painter ends up having to do all the work then the time will always increase, it can never decrease. 
Now our approach to solve the question Will be that if we have to Find out How much minimum time it takes For us to paint all the boards So why not we find out all the possible values of the time that can be taken for to paint these boards.

Instead, we reframe/ Redefine the problem as **binary search on the answer range** (the allowed maximum painting time). Logically find out the value of our minimum And maximum time. So anyway, whatever will be our answer, it will fall within this range. Definitely. We will found a range. of values But all these values are not valid. Means it is not possible to paint the boards in. All these times. We have to find out the minimum Possible value.

---

## 3. Search Space (Minimum & Maximum Time)
* **Lower bound (`min`):** — logically means That we should assign a separate painter to paint each board. Definitely we have a limit On the number of painters. But if we hypothetically think, So can we say that the work is going to be completed faster than ever.
* the length of the longest single board. Even with plenty of painters, the overall time cannot be less than the largest board because no board can be split.
- Suppose that if there is a 40 length board, Then it will definitely take 40 units To paint it, So even if the other painters. Finish their work first. The one with 40. Length. Board Takes exact 40 units time, So it will take us. 40 units to complete the overall work. 

* **Upper bound (`max`):** — We can say that The maximum time is also equal to the sum of all board lengths, which occurs when a single painter paints every board. It cannot take more than this time to paint all the boards.

Because the answer must lie inside this sorted range, we can binary search for the **smallest valid** time limit (`mid`).

---

## 4. Binary Search Logic
At each step, compute `mid` (Representing all maximum allowed time) Is possible for painting all boards with the given number of painters (M) and test feasibility using a helper function (`isPossible`):

* **If `mid` is feasible (valid):** We will try to find a smaller value on the left.
* **If `mid` is not feasible (invalid):** The time limit is too tight, so search the **right half**.
* **Search space reduction:** Halving the range at each step gives the logarithmic search factor $O(\log(\text{n}))$.

---

## 5. Feasibility Check: `isPossible(arr, n, m, mid)`
Simulates painting boards contiguously under the cap `mid`:

* **Initialization:** Start with `painters = 1` and `currentTime = 0`.
* **Simulation:** For each `board` in `arr`:
  * Check if the current painter can paint the board within the mid limit
  * Otherwise, increment `painters` by `1` (assign a new painter) and set `currentTime = board`.
* **Validation:** After iterating through all boards, Compare the total number of painters used with the giving limit m.
  * If the count is less than Or equal to M, return True Which means the mid Value is a valid possibility.
  * If the count is greater than M, Return False Which means it is not possible to Paint all boards within that time limit.
---
## 7. Implementation

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public static boolean isPossible(List<Integer> arr, int n, int m, int maxAllowedTime) {
    int painters = 1, time = 0;

    for(int i = 0; i < n; i++) {
        if(time + arr.get(i) <= maxAllowedTime) {
            time += arr.get(i);
        } else {
            painters++;
            time = arr.get(i);
        }
    }
    return painters <= m;
 
}

public static int minTimetoPaint(ArrayList<Integer> arr, int n, int m) {
    int sum = 0, maxVal = Integer.MIN_VALUE;
    for(int i = 0; i < n; i++) {
        sum += arr.get(i);
        maxVal = Math.max(maxVal, arr.get(i));
    }

    int st = maxVal, end = sum, ans = -1;

    while (st <= end) {
        int mid = st + (end - st) / 2;

        if (isPossible(arr, n, m, mid)) {
            ans = mid;
            end = mid - 1;
        } else { //right
            st = mid + 1;
        }
    }
    return ans;
}

public static void main(String[] args) {
    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(40, 30, 10, 20));
    int n = 4, m = 2;

    System.out.println(minTimetoPaint(arr, n, m));
}
```