## 01. Largest in Array

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1?source=explore)

### Problem Description

**Task:** Given an array arr[]. The task is to find the largest element and return it.Examples:Input: arr[] = [1, 8, 7, 56, 90]

#### Examples

##### Example 1

- **Output:**
```text
10
```
- **Explanation:** There is only one element which is the largest.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-08 07:48:28
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public static int largest(int[] arr) {
        // code here
        int curr = Integer.MIN_VALUE;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] > curr){
                curr = arr[i];
            } 
        }
        
        return curr;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-08 07:48:19
- **Status:** Correct
- **Marks:** 1

```java
class Solution {
    public static int largest(int[] arr) {
        // code here
        int curr = Integer.MIN_VALUE;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] > curr){
                curr = arr[i];
            } 
        }
        
        return curr;
    }
}
```

*Generated on: 08/12/2026, 07:49:08*