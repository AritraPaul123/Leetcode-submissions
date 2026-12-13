class Solution {
    public boolean checkValidGrid(int[][] grid) {
       return solve(grid, 0, 0, 0, grid.length);
    }
    boolean solve(int[][] grid, int r, int c, int expValue, int n){
        if(r<0 || c<0 || r>=n || c>= n || grid[r][c]!=expValue){
            return false;
        }
        if(expValue==n*n-1){
            return true;
        }
        boolean ans1=solve(grid, r-2, c+1, expValue+1, n);
        boolean ans2=solve(grid, r-1, c+2, expValue+1, n);
        boolean ans3=solve(grid, r+1, c+2, expValue+1, n);
        boolean ans4=solve(grid, r+2, c+1, expValue+1, n);
        boolean ans5=solve(grid, r+2, c-1, expValue+1, n);
        boolean ans6=solve(grid, r+1, c-2, expValue+1, n);
        boolean ans7=solve(grid, r-1, c-2, expValue+1, n);
        boolean ans8=solve(grid, r-2, c-1, expValue+1, n);
        return ans1 || ans2 || ans3 || ans4 || ans5 || ans6 || ans7 || ans8;
    }
}