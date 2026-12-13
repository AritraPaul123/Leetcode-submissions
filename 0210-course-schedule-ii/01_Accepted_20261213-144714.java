class Solution {
    public void dfs(Stack stack, int src, boolean[] vis, int[][] edges){
        vis[src]=true;
        for(int i=0;i<edges.length;i++){
            int u=edges[i][1];
            int v=edges[i][0];
            if(u==src){
                if(!vis[v]){
                    dfs(stack, v, vis, edges);
                }
            }
        }
        stack.push(src);
    }
    public boolean isCycleDfs(int src, boolean[] vis, boolean[] recpath, int[][] edges){
        vis[src]=true;
        recpath[src]=true;
        for(int i=0;i<edges.length;i++){
            int u=edges[i][1];
            int v=edges[i][0];
            if(u==src){
                if(!vis[v]){
                    if(isCycleDfs(v ,vis, recpath, edges)) return true;
                }else if(recpath[v]){
                    return true;
                }
            }
        }
        recpath[src]=false;
        return false;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        boolean[] vis=new boolean[numCourses];
        boolean[] recpath=new boolean[numCourses];
        int[] ans=new int[numCourses];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<numCourses;i++){
            vis[i]=false;
            recpath[i]=false;
        }
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if(isCycleDfs(i, vis, recpath, prerequisites)){ return new int[0];}
            }
        }
        for(int i=0;i<numCourses;i++){
            vis[i]=false;
        }
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                dfs(stack, i, vis, prerequisites);
            }
        }
        int i=0;
        while(stack.size()>0){
            ans[i++]=stack.pop();
        }
        return ans;
    }
}