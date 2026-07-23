# 📘 Day 1 – Big-O Notation, Time Complexity & Space Complexity

## 🎯 Objective

Understand the fundamentals of Big-O notation and analyze how the execution time and memory usage of different programs grow as the input size increases.

---

## 📚 Topics Covered

- Big-O Notation
- Time Complexity
- Space Complexity
- Common Growth Rates
  - O(1)
  - O(log n)
  - O(n)
  - O(n log n)
  - O(n²)

---

## 💻 Programs

## 1. O(1) – Constant Time
```
import java.util.*;
class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        System.out.println(str);
    }
}
```

**Program:** Print name.

**Pattern Used:** Constant Operation

**Time Complexity:** O(1)

**Space Complexity:** O(1)

---

## 2. O(log n) – Binary Search
```
import java.util.*;
class Main{
    public static void main(String[] args){
        int[] arr={2,4,6,8,10,12,14,16};
        int target=10;
        int left=0,right=arr.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(arr[mid]==target){
                System.out.println("Found");
                return;
            }
            if(arr[mid]<target)
                left=mid+1;
            else
                right=mid-1;
        }
        System.out.println("Not Found");
    }
}
```

**Program:** Search an element using Binary Search.

**Pattern Used:** Divide and Conquer.

**Time Complexity:** O(log n)

**Space Complexity:** O(1)

---

## 3. O(n) – Linear Loop
```
import java.util.*;
class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            System.out.println("Hello World");
        }
    }
}
```

**Program:** Print "Hello World" `n` times.

**Pattern Used:** Single Loop

**Time Complexity:** O(n)

**Space Complexity:** O(1)

---

## 4. O(n log n)

```
import java.util.*;
class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n;j=j*2){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```
**Program:** Nested loop where the inner loop doubles (`j = j * 2`).

**Pattern Used:** Outer Linear Loop + Inner Logarithmic Loop

**Time Complexity:** O(n log n)

**Space Complexity:** O(1)

---

## 5. O(n²)
```
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

**Program:** Print a star (`*`) pattern using nested loops.

**Pattern Used:** Nested Loops

**Time Complexity:** O(n²)

**Space Complexity:** O(1)

---

## 📷 Output Screenshots

<img width="1512" height="887" alt="image" src="https://github.com/user-attachments/assets/f8620e9a-8b1f-4096-9964-6e610737c6bb" />
<img width="1511" height="897" alt="image" src="https://github.com/user-attachments/assets/aab2e46a-07f5-42c9-a4f6-58e2cdcdce72" />
<img width="1515" height="890" alt="image" src="https://github.com/user-attachments/assets/42db3703-ceef-4411-8da9-5c9346a5c91f" />
<img width="1515" height="888" alt="image" src="https://github.com/user-attachments/assets/83b79e05-f6a0-439b-b083-2784b7eca9e9" />
<img width="1513" height="896" alt="image" src="https://github.com/user-attachments/assets/72ad2f76-8e4e-4d4f-a885-1a78c31b2c7b" />


---

## 📊 Complexity Summary

| Program | Pattern | Time | Space |
|----------|---------|------|-------|
| Hello World | Constant Operation | O(1) | O(1) |
| Binary Search | Divide and Conquer | O(log n) | O(1) |
| Print Hello World n Times | Single Loop | O(n) | O(1) |
| Nested Loop (j = j × 2) | Linear + Logarithmic | O(n log n) | O(1) |
| Star Pattern | Nested Loops | O(n²) | O(1) |

---

## 📝 Complexity Cheat Sheet

| Complexity | Description | Example |
|------------|-------------|---------|
| O(1) | Constant time | Print a value |
| O(log n) | Input size reduces by half each step | Binary Search |
| O(n) | One pass through the input | Single Loop |
| O(n log n) | Linear loop with logarithmic loop | Nested loop with `j = j × 2` |
| O(n²) | Two nested loops | Star Pattern |

---

## Interview Question

## What does O(n log n) mean?

**My Answer:**

The java program where the outer loop runs for n times and the inner loop executes half or double the times than that of outer loop leading to the time complexity of O(n log n). 

---

## ⏱ Time Spent

**2 Hours** (10AM - 12PM)

---
## What I learned:

I learned about the different types of time complexity and space complexity with Big-O notation.

---
## Mistake corrected:

Initially,I thought that all the nested loop follow O(n^2) complexity.Now,I found the difference between O(n log n) and O(n^2).

---
## Doubt or blocker:

No doubts in time and space complexity.

---

## ✅ Day 1 Status

**Status:** Complete ✔️
