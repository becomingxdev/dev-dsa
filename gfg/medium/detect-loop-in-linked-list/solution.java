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

class Solution {
    public boolean detectLoop(Node head) {
        // code here
        HashSet<Node> s = new HashSet<Node>();
        
        while(head != null) {
            
            if(s.contains(head)) {
                return true;
            }
            
            s.add(head);
            
            head = head.next;
        }
        
        return false;
    }
}