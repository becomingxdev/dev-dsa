# First Node of Loop in Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the  **head**  of a singly linked list. If a  **loop**  is present in the linked list then  **return**  the  **first**  node of the loop else return  **-1**.

 **Note:** Internally, pos(1 based index) is used to denote the position of the node that tail's next pointer is connected to. If pos = 0, it means the last node points to null, indicating there is no loop. Note that pos is not passed as a parameter.

 **Examples:** 

```
Input: pos = 2,
   
Output: 3
Explanation: We can see that there exists a loop in the given linked list and the first node of the loop is 3.
```

```
Input: pos = 0,
   
Output: -1
Explanation: No loop exists in the above linked list. So the output is -1.

```

 **Constraints:** 
1 ≤ no. of nodes ≤ 106
1 ≤ node->data ≤ 106

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T08:43:33.210Z  

```java
/*
class Node {
    int data;
    Node next;

    Node(int x)
    {
        data = x;
        next = null;
    }
};
*/

class Solution {
    public int cycleStart(Node head) {
        
        //doing with hashset as it saves the time complexity
        HashSet<Node> s = new HashSet<Node>();
        
        while(head != null) {
            
            if(s.contains(head)) {
                return head.data;
            }
            
            s.add(head);
            head = head.next;
            
        }
        
        return -1;
        
        //for using slow and fast pointer: 1) find if loop exist. Set slow to head and keep fast as it is. Then move one at a time
        // Node slow = head;
        // Node fast = head;
        
        // while(fast != null && fast.next != null) {
        //     slow = slow.next;
        //     fast = fast.next.next;
            
        //     if(slow == fast) {
        //         slow = head;
        //         while(slow != fast) {
        //             slow = slow.next;
        //             fast = fast.next;
        //         }
        //         return slow.data;
        //     }
        // }
        // return -1;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-first-node-of-loop-in-linked-list--170645/1)