/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public int lengthOfLoop(Node head) {
        
        Node slow = head;
        Node fast = head;
        
        while(fast != null && fast.next != null) {
            
            slow = slow.next;
            fast = fast.next.next;
            int count = 1;
            
            if(slow == fast) {
                
                slow = slow.next;
                
                while(slow != fast) {
                    count++;
                    slow = slow.next;
                }
                
                return count;
            }
        }
        
        return 0;
        
    }
}