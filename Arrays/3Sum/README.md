# LeetCode 15 – 3Sum

## Problem Link
[LeetCode – 3Sum](https://leetcode.com/problems/3sum/)

## Problem Details
- **Problem Number:** 15
- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sorting + Two Pointers

## Problem Description
Given an integer array `nums`, find all unique triplets `[nums[i], nums[j], nums[k]]` such that:

`nums[i] + nums[j] + nums[k] == 0`

The solution must not contain duplicate triplets.

## Approach: Sorting + Two Pointers

1. Sort the input array in ascending order.
2. Iterate through the array and fix one element at a time.
3. Initialize two pointers:
   - `left = i + 1`
   - `right = nums.length - 1`
4. Calculate the sum of the three selected elements.
5. If the sum is zero, add the triplet to the result.
6. If the sum is less than zero, move the left pointer forward.
7. If the sum is greater than zero, move the right pointer backward.
8. Skip duplicate elements to ensure unique triplets.

## Example

**Input:**
```text
nums = [-1, 0, 1, 2, -1, -4]
```

**Output:**
```text
[[-1, -1, 2], [-1, 0, 1]]
```

## Complexity Analysis

| Complexity | Value |
|---|---|
| Time Complexity | O(n²) |
| Auxiliary Space | O(1), excluding sorting (implementation-dependent) |
| Result Space | O(k), where k is the number of unique triplets |

## Key Concepts
- Array Sorting
- Two Pointers
- Duplicate Handling
- Array Traversal

## Key Takeaway
Sorting the array allows the two-pointer technique to efficiently find triplets with a target sum of zero while avoiding duplicate results.

The optimized solution reduces the time complexity from O(n³) using brute force to O(n²).
