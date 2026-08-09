# 📘 Day 3 – Two Pointers & Sliding Window Patterns
## 🎯 Objective

Learn and practice two important problem-solving patterns: **Two Pointers** and **Sliding Window**. The focus was on identifying when to use two pointers for array/string problems and when to use a sliding window for continuous subarray or substring problems.

---

# 📚 Topics Covered

* Two Pointer Technique
* Sliding Window
* Time and Space Complexity

---

# 💻 Problems Solved

## 1️⃣ Valid Palindrome (LeetCode #125)

**Pattern Used:** Two Pointers

**Explanation:**
Two pointers are placed at the beginning and end of the string. Non-alphanumeric characters are skipped, and the characters at both pointers are compared while moving toward the center. If all valid characters match, the string is a palindrome.

**Time Complexity:** O(n)

**Space Complexity:** O(1)

---

## 2️⃣ Move Zeroes (LeetCode #283)

**Pattern Used:** Two Pointers / In-place Operation

**Explanation:**
The `right` pointer traverses the array while the `left` pointer keeps track of the position where the next non-zero element should be placed. Non-zero elements are moved forward while maintaining their relative order, and the operation is performed in-place.

**Time Complexity:** O(n)

**Space Complexity:** O(1)

---

## 3️⃣ Longest Substring Without Repeating Characters (LeetCode #3)

**Pattern Used:** Sliding Window

**Explanation:**
A sliding window is maintained using `left` and `right` pointers. The `right` pointer expands the window, and when a duplicate character is found, the `left` pointer moves forward until the window contains unique characters again. The maximum valid window length is tracked.

**Time Complexity:** O(n)

**Space Complexity:** O(k), where `k` is the number of distinct characters.

---

# 📷 Output Screenshots

### Valid Palindrome

<img width="1917" height="962" alt="image" src="https://github.com/user-attachments/assets/8d019c30-de44-4449-874e-14889b3b24e0" />


### Move Zeroes

<img width="1917" height="970" alt="image" src="https://github.com/user-attachments/assets/2b580d29-de9a-48df-9a82-74e0e8f9f7ef" />


### Longest Substring Without Repeating Characters

<img width="1917" height="967" alt="image" src="https://github.com/user-attachments/assets/2fb1c080-2efc-43d9-ac39-82afba67468c" />


---

# 📊 Complexity Summary

| Problem                                        | Pattern                 | Time | Space |
| ---------------------------------------------- | ----------------------- | ---- | ----- |
| Valid Palindrome                               | Two Pointers            | O(n) | O(1)  |
| Move Zeroes                                    | Two Pointers / In-place | O(n) | O(1)  |
| Longest Substring Without Repeating Characters | Sliding Window          | O(n) | O(k)  |

---

# 🎥 Project / Career Task

## Pattern Recognition – When to Use Two Pointers or Sliding Window?

**Two Pointers:**

Two pointers can be used when two indexes can move through an array or string without repeatedly checking the same elements. It is useful for problems involving comparisons, sorted arrays, reversing, partitioning, or moving elements in-place.

**Sliding Window:**

A sliding window is useful when we need to work with a continuous subarray or substring. One pointer expands the window and the other shrinks it when the current window becomes invalid. It is commonly used for finding longest, shortest, or valid continuous ranges.

---

# 💼 Interview Question

## Two Pointers versus Sliding Window?

Two pointers use two indexes to efficiently traverse an array or string, and the pointers can move in different ways depending on the problem. Sliding window is a specific use of two pointers where the two indexes represent the boundaries of a continuous range. I would use two pointers for comparison or in-place problems, and sliding window when I need to find a valid or maximum/minimum continuous subarray or substring.

---

# ⏱ Time Spent

**2 Hours** *10AM - 12PM*

---

# 📖 What I Learned

Learned how the two-pointer and sliding window technique can reduce unnecessary nested loops.


---

# 🔧 Mistake Corrected

Initially, I was trying to solve array and string problems using brute force or repeated traversal. I learned to identify whether two pointers or a sliding window can reduce the solution to O(n) time.

---

# ❓ Doubt / Blocker

Need more practice identifying when a problem should use two pointers and when it requires a sliding window, especially for problems involving subarrays and substrings.

---


## ✅ Day 3 Status

**Status:** Complete ✔️
