class Solution {
    public void dfs(int i, int j, int[][] image, int newColor, int orgColor){
        if(i<0 || j<0 || i>=image.length || j>=image[0].length || image[i][j]==newColor || image[i][j]!=orgColor){
            return;
        }
        image[i][j]=newColor;
            dfs(i-1, j, image, newColor, orgColor);
            dfs(i+1, j, image, newColor, orgColor);
            dfs(i, j-1, image, newColor, orgColor);
            dfs(i, j+1, image, newColor, orgColor);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        dfs(sr, sc, image, color, image[sr][sc]);
        return image;
    }
}