/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        Node fast=head;
        Node slow=head;
        while(k-->0){
            if(fast == null){
               return -1; 
            }
             
            fast=fast.next;
        }
        while(fast!=null){
           //  if(fast==null|| fast.next==null) return-1;
            slow=slow.next;
            fast=fast.next;
        }
        return slow.data;
    }
}