class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
        // code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
         for(int i=0;i<V;i++){
             ans.add(new ArrayList<>());
             
         }
         for(int i=0;i<edges.length;i++){
             int u=edges[i][0];
             int v=edges[i][1];
             ans.get(u).add(v);
             ans.get(v).add(u);
         }
         return ans;
         
    }
}