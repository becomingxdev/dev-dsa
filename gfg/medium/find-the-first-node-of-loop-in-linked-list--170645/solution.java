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