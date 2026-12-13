class Solution {
    public void dfs(int i, int j, char[][] grid, boolean[][] vis){
        int m=grid.length, n=grid[0].length;
        if(i<0 || j<0 || i>=m || j>=n || vis[i][j]==true || grid[i][j]=='0'){
            return;
        } 
                vis[i][j]=true;

        dfs(i+1, j, grid, vis);
        dfs(i-1, j, grid, vis);
        dfs(i, j+1, grid, vis);
        dfs(i, j-1, grid, vis);
    }
    public int numIslands(char[][] grid) {
        int islands=0;
        int m=grid.length, n=grid[0].length;
        boolean[][] vis=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                vis[i][j]=false;
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]=='1'){
                    dfs(i, j, grid, vis);
                    islands++;
                }
            }
    }
    return islands;
}
}