class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(word.charAt(0)==board[i][j]){
                    if(find(i, j, 0, board, word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean find(int r, int c, int idx, char[][] board, String word){
        if(idx==word.length()){
            return true;
        }
        if(r<0 || c<0 || r>=board.length || c>=board[0].length || board[r][c]!=word.charAt(idx)){
            return false;
        }
        Character temp=board[r][c];
        board[r][c]='$';
        boolean ans1=find(r-1, c, idx+1, board, word);
        boolean ans2=find(r, c+1, idx+1, board, word);
        boolean ans3=find(r, c-1, idx+1, board, word);
        boolean ans4=find(r+1, c, idx+1, board, word);
        board[r][c]=temp;
        return ans1||ans2||ans3||ans4;
    }
}