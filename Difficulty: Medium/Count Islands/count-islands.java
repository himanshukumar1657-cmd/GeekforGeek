class Pair{
    int x;
    int y;
   Pair(int x,int y){
        this.x=x;
        this.y=y;
    } 
}
class Solution {
   
    public void bfs(char[][] grids,int i,int j,boolean[][] vis){
        int m=grids.length;
        int n=grids[0].length;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(i,j));
        vis[i][j]=true;
        while(!q.isEmpty()){
            Pair node=q.poll();
            int row=node.x;
            int col=node.y;
            if(row+1<m){
               if(grids[row+1][col]=='L' && vis[row+1][col]==false){
                   q.add(new Pair(row+1,col));
                   vis[row+1][col]=true;
               }  
            }
            if(row-1>=0){
               if(grids[row-1][col]=='L' && vis[row-1][col]==false){
                   q.add(new Pair(row-1,col));
                   vis[row-1][col]=true;
               }
            }
            if(col+1<n){
                if(grids[row][col+1]=='L' && vis[row][col+1]==false){
                   q.add(new Pair(row,col+1));
                   vis[row][col+1]=true;
                }
            }
            if(col-1>=0){
                if(grids[row][col-1]=='L' && vis[row][col-1]==false){
                   q.add(new Pair(row,col-1));
                   vis[row][col-1]=true;
                }
                
                
            }
            if (row+1 < m && col+1 < n &&
                       grids[row+1][col+1] == 'L' && !vis[row+1][col+1]) {
                       vis[row+1][col+1] = true;
                       q.add(new Pair(row+1, col+1));
                   }
                   if (row+1 < m && col-1 >= 0 &&
                       grids[row+1][col-1] == 'L' && !vis[row+1][col-1]) {
                       vis[row+1][col-1] = true;
                       q.add(new Pair(row+1, col-1));
                   }
                   if (row-1 >= 0 && col+1 < n &&
                       grids[row-1][col+1] == 'L' && !vis[row-1][col+1]) {
                       vis[row-1][col+1] = true;
                       q.add(new Pair(row-1, col+1));
                   }
                   if (row-1 >= 0 && col-1 >= 0 &&
                       grids[row-1][col-1] == 'L' && !vis[row-1][col-1]) {
                       vis[row-1][col-1] = true;
                       q.add(new Pair(row-1, col-1));
                   }
            
        }
            }
    
    
    public int countIslands(ArrayList<String> grid) {
        int m=grid.size();
        int n=grid.get(0).length();
        char grids [][]=new char[m][n];
        boolean vis[][]=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grids[i][j]=grid.get(i).charAt(j);
            }
        }
        int count=0;
         for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grids[i][j]=='L'&& vis[i][j]==false){
                    bfs(grids,i,j,vis);
                    count++;
                }
            }
        }
        return count;
        
    }
}