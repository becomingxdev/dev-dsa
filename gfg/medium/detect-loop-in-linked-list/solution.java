/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

// class Solution {
//     public boolean detectLoop(Node head) {
//         // code here
//         HashSet<Node> s = new HashSet<Node>();
        
//         while(head != null) {
            
//             if(s.contains(head)) {
//                 return true;
//             }
            
//             s.add(head);
            
//             head = head.next;
//         }
        
//         return false;
//     }
// }

class Solution {
    public boolean detectLoop(Node head) {
        
        Node slow = head;
        Node fast = head;
        
        while(fast != null && fast.next != null) {
            
            slow = slow.next;
            fast = fast.next.next;
            
            if(slow == fast) {
                return true;
            }
        }
        
        return false;
    }
}