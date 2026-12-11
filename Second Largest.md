## 01. Second Largest

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/second-largest3735/1)

### Problem Description

**Task:** Given an array of positive integers arr[], return the second largest element from the array. If the second largest element doesn't exist then return -1.Note: The second largest element should not be equal to the largest element.Examples:Input: arr[] = [12, 35, 1, 10, 34, 1]

#### Examples

##### Example 1

- **Output:**
```text
-1
```
- **Explanation:** The largest element of the array is 10 and the second largest element does not exist.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (4)

#### Solution 1 (Java)

- **Submitted:** 2026-12-11 23:23:41
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-11 23:22:57
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-11 23:18:55
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;
    }
}
```

#### Solution 4 (Java)

- **Submitted:** 2026-12-11 23:18:17
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int getSecondLargest(int[] arr) {

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;
    }
}
```

*Generated on: 11/12/2026, 23:23:48*