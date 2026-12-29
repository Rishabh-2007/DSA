# Time & Space Complexity Cheat Sheet

## Common Complexities (Fastest to Slowest)
| Complexity | Name | Typical Example |
|---|---|---|
| O(1) | Constant | Array access, HashMap lookup (avg) |
| O(log n) | Logarithmic | Binary search |
| O(n) | Linear | Single loop traversal |
| O(n log n) | Linearithmic | Merge sort, Quick sort (avg), Heap sort |
| O(n^2) | Quadratic | Nested loops, Bubble/Insertion sort |
| O(2^n) | Exponential | Naive recursion (Fibonacci, Subsequences) |

## Core Java Data Structures
| Structure | Access | Search | Insert | Delete |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| ArrayList | O(1) | O(n) | O(1) amortized (end) | O(n) |
| LinkedList | O(n) | O(n) | O(1) (head/tail) | O(1) (at ref) |
| Stack / Queue | O(n) | O(n) | O(1) | O(1) |
| HashMap / HashSet | - | O(1) avg | O(1) avg | O(1) avg |
| PriorityQueue (Heap) | O(1) peek | O(n) | O(log n) | O(log n) |
