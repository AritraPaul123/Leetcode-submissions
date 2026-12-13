class Solution {
    boolean isSafe(char num , int row, int col, char[][] board){
        int n=board.length;
        int sr=((row/3)*3);
        int sc=((col/3)*3);
        for(int j=0;j<n;j++){
            if(board[row][j]==num){
                return false;
            }
        }
        for(int i=0;i<n;i++){
            if(board[i][col]==num){
                return false;
            }
        }
        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(board[i][j]==num){
                    return false;
                }
            }
        }
        return true;
    }
    boolean solve(int row, int col, char[][] board){
        if(row==9){
            return true;
        }
        if(board[row][col]!='.'){
        if(col==8){
                   return solve(row+1, 0, board);
                }else{
                    return solve(row, col+1, board);
                }
        }
        if(board[row][col]=='.'){
        for(char dig='1';dig<='9';dig++){
            if(isSafe(dig, row, col, board)){
                board[row][col]=dig;
                boolean solved;
                if(col==8){
                    solved=solve(row+1, 0, board);
                }else{
                    solved=solve(row, col+1, board);
                }
                if(solved){
                    return true;
                }
                board[row][col]='.';
            }
        }
    }
    return false;
}
    public void solveSudoku(char[][] board) {
        solve(0, 0, board);
    }
}