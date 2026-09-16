/*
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
    public int getNode(Node head, int k) {
        // code here
        if(head==null) return-1;
        Node temp=head;
        for(int i=1;i<k;i++){
            if(temp.next==null || temp==null) return -1;
            temp=temp.next;
        }
        return temp.data;
    }
}