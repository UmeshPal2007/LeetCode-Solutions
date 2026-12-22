# Aggressive Cows

## Problem Statement
Assign $C$ cows to $N$ stalls such that the **minimum distance** between them is the **largest possible**. 
* **Goal:** Return the largest minimum distance.

---

## Initial Observations & Approach
* **Unsorted Input:** We already know that the stalls array is not necessarily sorted. Therefore, there is no logic in applying Binary Search directly on the given array.
* **Search Space Analysis:** Instead, we are going to analyze what possible values our answer can take (Binary Search on Answer).
* Our answer should be the **largest minimum distance**.
* If we can find out all possible values of the minimum distance, we can easily pick the largest value among them and mark it as our answer.

---

## Finding the Search Space Range (Lowest & Highest Possible Values)

### 1. Constraint Check (Minimum Cows)
* Can we say that we will always have a minimum of two cows ($C \ge 2$)?
* Yes! Because If there is only a single cow, the Aggressive Cows problem doesn't make sense. The aggressive cow problem makes sense only when at least two cows can fight, so we try to maximize the minimum distance between them.

### 2. Lowest Possible Minimum Distance (`start`)
* If we place a cow in any stall $x$, and the second cow in the very next possible position $(x + 1)$:
  * Since only **1 cow can fit in 1 stall**, we cannot place two cows closer than this.
  * No matter which case we take, the minimum distance between two cows will always remain at least $1$ (it cannot be less than $1$).
* **Therefore, the lowest value for minimum distance is:**
  $$\text{Lowest possible minimum distance} = 1$$

### 3. Highest Possible Minimum Distance (`end`)
* The highest value of minimum distance for any number of stalls occurs when we place two cows at the **farthest possible positions**:
  * Place the first cow at the **smallest** stall value.
  * Place the second cow at the **largest** stall value.
* A distance greater than this is not possible for the given array.
* **Therefore, the highest possible minimum distance is:**
  $$\text{Highest Possible Minimum Distance} = \max(\text{array}) - \min(\text{array})$$

---

## Redefining the Problem with Binary Search
* Now that we have found the lowest (`1`) and highest (`max - min`) values for our minimum distance, we have our **answer space range**.
* We are guaranteed that our final answer lies within this range. However, it is **not necessary** that every single value within this range is a valid answer.
* Our task is now to:
  1. Find a **possible answer** within this range.
  2. Try to find the **largest** among those possible values.

### Basic Principle of Binary Search
* How do we halve our search space (where the answer can be found)?
* How do we decide at every step whether our answer lies on the **left** or on the **right**?
* **First Step:** Find out `mid`:
  $$\text{mid} = \text{start} + \frac{\text{end} - \text{start}}{2}$$

---

## Checking if `mid` is a Possible Answer
We need to check whether our calculated `mid` distance is a valid minimum distance to place all $C$ cows.

* If the `mid` distance is **not** a possible distance, it means we cannot place all cows inside the stalls while maintaining at least `mid` distance between them.
* **How to check:**
  1. Visualize the stalls on a **number line**.
  2. Whenever we imagine placing cows in stalls, we **arrange our stalls in ascending order (sort the array)**.
  3. Start placing the cows in a continuous/greedy manner:
     * Place the **first cow** at the first available stall position (`stalls[0]`).
     * Continue placing subsequent cows in the next stall that satisfies the minimum distance `mid`.

---

## General Pattern & Intuition (Key Takeaway)
* **Pattern Recognition:** Whenever we come across problems asking us to find:
  * The **minimum of some maximum value**, OR
  * The **maximum of some minimum value**
  
  We can apply this exact same logic:
  1. Find a **range** for the possible answer.
  2. Apply **Binary Search** over that range.
  3. At each step (`mid`), write a check function to determine if that value can be a **possible answer**.

> **Study Tip:** If we solve even **one** of these pattern-based problems really well, it becomes much easier to solve similar problems intuitively, build their logic, and write their solutions on our own. When doing DSA, it isn't compulsory to see or memorize the solution to every problem—instead, Basically, we have to solve one problem deeply to derive the intuition, recognize the common pattern, and apply it to the rest problems intuitively.

```java
import java.util.Arrays;

public class Main {

  public static boolean isPossible(int[] arr, int N, int C, int minAllowedDist) { //mid is renamed as minAllowedDist here
      int cows = 1, lastStallPos = arr[0];

      for (int i = 1; i < N; i++) {
        if(arr[i] - lastStallPos >= minAllowedDist) {
          cows++;
          lastStallPos = arr[i];
        }

        if (cows == C) {
            return true;
        }
      }
      return false;
  }

  public static int getDistance(int[] arr, int N, int C) { //gets parameters
    Arrays.sort(arr); //SORTING

    int st = 1, end = arr[N - 1] - arr[0], ans = -1; //st = 1; end = 8; ans = -1 is a placeholder which changes automatically

    while (st <= end) {
      int mid = st + (end - st) / 2;

      if(isPossible(arr, N, C, mid)) { //calls isPossible with arr, N, C, mid as Parameters.
        ans = mid;
        st = mid + 1;
      } else {
        end = mid - 1;
      }
    }
    return ans;
  }

  public static void main(String[] args) { //main starts the java code
    int N = 5, C = 3;
    int[] arr = {1, 2, 8, 4, 9};

    System.out.println(getDistance(arr, N, C)); //calls getDistance with arr, N, C as Parameters.
  }
}
```