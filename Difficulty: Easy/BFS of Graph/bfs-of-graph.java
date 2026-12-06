class Solution {
    public void bfs(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans,boolean vis[]){
        Queue<Integer> q=new LinkedList();
        q.add(0);
        vis[0]=true;
        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);
            for(int i:adj.get(node)){
                if(vis[i]==false){
                    vis[i]=true;
                    q.add(i);
                }
            }
        }
        
    }
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans=new ArrayList<>();
        boolean vis[]=new boolean[adj.size()];
        bfs(adj,ans,vis);
        return ans;
    }
}