/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */

class Solution {
    public void find(Node root,int []l,int pos){
        if(root==null) return;
        
        l[0]=Math.min(l[0],pos);
        l[1]=Math.max(l[1],pos);
        find(root.left,l,pos-1);
        find(root.right,l,pos+1);
        
    }
    public void topView1(Node root,int val[],int pos,int level[], int l){
        if(root==null) return;
       if(level[pos]>l){
           val[pos]=root.data;
           level[pos]=l;
           
       }
        topView1(root.left,val,pos-1,level,l+1);
        topView1(root.right,val,pos+1,level,l+1);
        
        
    } 
    public ArrayList<Integer> topView(Node root){
        if(root==null) return (new ArrayList<>());
        int l[]={0,0};
        find(root,l,0);
        int[]val=new int[l[1]-l[0]+1];
        int[]level=new int[l[1]-l[0]+1];
        Arrays.fill(level,Integer.MAX_VALUE);
        ArrayList<Integer> ans=new ArrayList();
        topView1(root,val,l[0]*-1,level,0);
        for(int i:val){
            ans.add(i);
            
        }
        return ans;
        
        
        
        
    }
}