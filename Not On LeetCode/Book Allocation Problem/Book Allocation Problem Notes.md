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

* **Lower bound (`start`):** `0` 
* **Upper bound (`end` / `high`):** \sum \text{all pages} (when all books are given to a single student).

Because this answer range (`start` to `end`) is naturally **sorted**, binary search can halve the search space at each step, giving a search complexity of $O(\log(\text{range}))$.

---

## 3. Binary Search Logic & Pointer Updates
Let `mid` be the candidate maximum number of pages a student is allowed to receive. We test whether `mid` is a **valid** or **invalid** limit:

* **Case 1 — `mid` is Invalid:** The limit `mid` is too small to allocate all books within $M$ students under the given rules. The valid answer must lie in the **right half** of the range.
  * Discard the left half and update `start = mid + 1`.
* **Case 2 — `mid` is Valid:** We can allocate the books without exceeding `mid` pages per student within the allowed students, so `mid` is a possible answer. To find an **even smaller** valid maximum, search the **left half** of the range.
  * Record/keep `mid` as a candidate and update `end = mid - 1`.
* **Termination:** Stop the binary search once `start` crosses `end` (`start > end`).

---

## 4. Checking Validity of `mid` (Greedy Allocation)
To check whether a candidate limit `mid` is achievable:

* Iterate through the books **contiguously** and accumulate pages for the current student while keeping the student's total pages within the allowed limit (`mid`).
* If adding the next book would exceed `mid` (or once the current student's limit is reached), assign that book to a **new student** and start counting pages from that book.
* After processing all books, count how many students were required:
  * If the number of students needed **exceeds $M$**, then `mid` is **invalid** (allocation is not possible within $M$ students).
  * If the number of students needed is **within / less than or equal to $M$**, then `mid` is **valid** (since any extra remaining students could be given a single book by splitting existing allocations if needed, as long as $M \le N$).

---

## Quick Reference Summary
* **Search Space:** `[0, sum(pages)]` (sorted answer space)
* **When `mid` is valid:** Move left (`end = mid - 1`) to try a smaller maximum
* **When `mid` is invalid:** Move right (`start = mid + 1`) to allow a larger maximum
* **Edge Case:** If $M > N$, return `-1` immediately