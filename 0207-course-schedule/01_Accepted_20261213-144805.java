class Solution {
    public boolean isCycleDfs(int src, boolean[] vis, boolean[] recpath, int[][] edges){
        vis[src]=true;
        recpath[src]=true;
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int u=edges[i][1];
            if(u==src){
                if(!vis[v]){
                    if(isCycleDfs(v, vis, recpath, edges)) return true;
                }else if(recpath[v]){
                    return true;
                }
            }
        }
        recpath[src]=false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean[] vis=new boolean[numCourses];
        boolean[] recpath=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            vis[i]=false;
        }
        for(int i=0;i<numCourses;i++){
            recpath[i]=false;
        }
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if(isCycleDfs(i, vis, recpath, prerequisites)){
                    return false;
                }
            }
        }
        return true;
    }
}