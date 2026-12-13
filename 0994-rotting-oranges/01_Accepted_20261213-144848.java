public class Triplet{
    int i, j, time;
    public Triplet(int i, int j, int time){
        this.i=i;
        this.j=j;
        this.time=time;
    } 
}
class Solution {
    int ans=0;
    Queue<Triplet> queue=new LinkedList<>();
    public void bfs(int[][] grid, boolean[][] vis){
        int m=grid.length, n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]==2){
                    queue.offer(new Triplet(i, j, 0));
                    vis[i][j]=true;
                }
            }
        }

        while(!queue.isEmpty()){
            Triplet t=queue.poll();
            ans=Math.max(ans, t.time);
            int i=t.i;
            int j=t.j;
            if(i-1>=0&&vis[i-1][j]==false&&grid[i-1][j]==1){
                queue.offer(new Triplet(i-1,j,t.time+1));
                vis[i-1][j]=true;
            }
            if(i+1<m&&vis[i+1][j]==false&&grid[i+1][j]==1){
                queue.offer(new Triplet(i+1,j,t.time+1));
                vis[i+1][j]=true;
            }
            if(j-1>=0&&vis[i][j-1]==false&&grid[i][j-1]==1){
                queue.offer(new Triplet(i,j-1,t.time+1));
                vis[i][j-1]=true;
            }
            if(j+1<n&&vis[i][j+1]==false&&grid[i][j+1]==1){
                queue.offer(new Triplet(i,j+1,t.time+1));
                vis[i][j+1]=true;
            }
        }
    }
    public int orangesRotting(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        boolean[][] vis=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                vis[i][j]=false;
            }
        }

        bfs(grid, vis);

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]==1){
                    return -1;
                }
            }
        }
        return ans;
    }
}