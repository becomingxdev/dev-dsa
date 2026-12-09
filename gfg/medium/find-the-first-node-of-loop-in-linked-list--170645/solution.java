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
        
    }
}