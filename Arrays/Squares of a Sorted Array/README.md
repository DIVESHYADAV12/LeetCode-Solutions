# LeetCode 977 – Squares of a Sorted Array

**Problem:** [Squares of a Sorted Array – LeetCode](https://leetcode.com/problems/squares-of-a-sorted-array/)

**Difficulty:** Easy

**Language:** Java

**Approach:** Two Pointers

## 💡 Problem Description

Given an integer array `nums` sorted in non-decreasing order, return an array containing the squares of each number, also sorted in non-decreasing order.

The input array can contain both negative and positive numbers.

## 🚀 Approach: Two Pointers

Instead of squaring every element and sorting the resulting array, we can use the Two Pointers technique to achieve linear time complexity.

### Algorithm

1. Initialize two pointers:
   - `left` at the beginning of the array.
   - `right` at the end of the array.
2. Create a new result array of the same length.
3. Compare the squares of the elements at both pointers.
4. Place the larger square at the last available position in the result array.
5. Move the corresponding pointer inward.
6. Continue until all elements are processed.

### Why Two Pointers?

Since the original array is already sorted, the largest absolute value must be at either end of the array.

By comparing both ends, we can identify the largest square without sorting the result again.

## 📌 Examples

**Example 1:**

Input:
```text
nums = [-4, -1, 0, 3, 10]
```

Output:
```text
[0, 1, 9, 16, 100]
```

**Example 2:**

Input:
```text
nums = [-7, -3, 2, 3, 11]
```

Output:
```text
[4, 9, 9, 49, 121]
```

## ⏱️ Complexity Analysis

| Complexity | Value |
|---|---|
| Time Complexity | O(n) |
| Auxiliary Space | O(1) |
| Output Space | O(n) |

**Explanation:**
- Time: Each element is processed exactly once.
- Auxiliary Space: Only a constant number of pointers and variables are used, excluding the output array.
- Output Space: A new array of size n is created.

## 📚 Key Concepts Learned

- Two Pointers technique
- Array traversal
- Handling negative and positive numbers
- Comparing absolute values
- Optimizing time complexity
- Building a sorted array without an additional sorting operation

## 🎯 Key Takeaway

The Two Pointers technique helps optimize this problem from O(n log n) to O(n) by utilizing the sorted nature of the input array.

---

*Practicing DSA consistently, one problem at a time.*
