/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/

class Solution {
    public void leftVie1(ArrayList<Integer> ans,Node root){
        Queue<Node>ans1=new LinkedList<>();
        ans1.add(root);
        while(!ans1.isEmpty()){
            
            int level=ans1.size();
            for(int i=0;i<level;i++){
                Node node=ans1.poll();
                if(i==0){
                    ans.add(node.data);
                }
            if(node.left!=null) ans1.add(node.left);
            if(node.right!=null) ans1.add(node.right);
                
            }
            
        }
        
    }
    public ArrayList<Integer> leftView(Node root) {
        if(root==null) return(new ArrayList());
      ArrayList<Integer>ans=new ArrayList();
      leftVie1(ans,root);
      return ans;
      
        
    }
}