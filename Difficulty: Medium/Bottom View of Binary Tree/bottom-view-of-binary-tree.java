/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/

class Solution {
    public void findlf(Node root,int l[],int pos){
        if(root==null) return;
        l[0]=Math.min(l[0],pos);
        l[1]=Math.max(l[1],pos);
        findlf(root.left,l,pos-1);
        findlf(root.right,l,pos+1);
    }
    public void bottomView1(Node root,int pos,int []level,int[]val,int l){
        if(root==null) return;
        if(l>=level[pos]){
            val[pos]=root.data;
            level[pos]=l;
        }
    
       bottomView1(root.left,pos-1,level,val,l+1);
       bottomView1(root.right,pos+1,level,val,l+1);
    }
    public ArrayList<Integer> bottomView(Node root) {
        if(root==null) return new ArrayList<>();
        int l[]={0,0};
        findlf(root,l,0);
        int val[]=new int[l[1]-l[0]+1];
        int level[]=new int[l[1]-l[0]+1];
        Arrays.fill(level,Integer.MIN_VALUE);
        bottomView1(root,l[0]*-1,level,val,0);
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i:val){
            ans.add(i);
        }
        return ans;
        
        
        
    }
}