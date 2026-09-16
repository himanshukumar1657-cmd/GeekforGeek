/* Structure of Linked List Node
class Node
{
    int data;
    Node next;

    Node(int d)
    {
        this.data = d;
        this.next = null;
    }
}
*/
class Solution {
    Node deleteNode(Node head, int x) {
        // code here
        Node pre=null;
        Node temp=head;
        if(x==1){
            head=temp.next;
           // temp=null;
             return head;
             }
            
        for(int i=1;i<x;i++){
            pre=temp;
            temp=temp.next;
        }
        
        pre.next=temp.next;
       // temp=null;
        return head;
    }
}