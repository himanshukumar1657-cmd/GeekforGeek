class Solution {
    public void bfs( ArrayList<ArrayList<Integer>> edges,int i, boolean []vis){
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        vis[i]=true;
        while(!q.isEmpty()){
            int node=q.poll();
        for(int j:edges.get(node)){
            if(vis[j]==false){
                vis[j]=true;
                q.add(j);
                
            }
        }
            
        }
        
        
    }
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges){
        boolean vis[]=new boolean[V];
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<V;i++){
            ans.add(new ArrayList<>());
        }
        for(ArrayList<Integer> edge:edges){
            int u=edge.get(0);
            int v=edge.get(1);
            ans.get(u).add(v);
            ans.get(v).add(u);
        }
        int count=0;
        for(int i=0;i<V;i++){
            if(!vis[i]){
                count++;
                bfs(ans,i,vis);
            }
        }
        
       return count; 
    }
}