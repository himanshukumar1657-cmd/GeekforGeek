class Solution {
    public boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        //   code here
        for(int i:adj.get(u)){
            if(i==v){
                return true;
            }
            
        }
        return false;
    }
}