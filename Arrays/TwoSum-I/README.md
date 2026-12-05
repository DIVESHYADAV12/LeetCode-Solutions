# LeetCode 1 – Two Sum

**Problem:** [Two Sum – LeetCode](https://leetcode.com/problems/two-sum/)

**Language:** Java

**Approach:** Sorting + Two Pointers

## 💡 Approach
1. Create a 2D array to store numbers along with their original indices.
2. Sort the array in ascending order using `Arrays.sort()`.
3. Initialize two pointers: `left` at the beginning and `right` at the end.
4. Calculate the sum of both elements.
5. If the sum equals the target, return their original indices.
6. If the sum is smaller, move `left` forward.
7. If the sum is greater, move `right` backward.

## 💻 Complexity Analysis

- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

## 📌 Example

**Input:**
```text
nums = [3, 2, 4]
target = 6
```

**Output:**
```text
[1, 2]
```

**Explanation:**
`nums[1] + nums[2] = 2 + 4 = 6`

## 📚 Key Learnings
- Java Arrays.sort()
- Two Pointers technique
- Custom Comparator
- Preserving original indices
- Time and Space Complexity

## 🔍 Other Approaches

| Approach | Time | Space |
|---|---|---|
| Brute Force | O(n²) | O(1) |
| Sorting + Two Pointers | O(n log n) | O(n) |
| HashMap | O(n) average | O(n) |

---

*Practicing DSA consistently, one problem at a time.*
