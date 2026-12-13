class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSet=new HashSet[9];
        Set<Character>[] colSet=new HashSet[9];
        Set<Character>[] gridSet=new HashSet[9];
        for(int i=0;i<9;i++){
            rowSet[i]=new HashSet<>();
            colSet[i]=new HashSet<>();
            gridSet[i]=new HashSet<>();
        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                int gridNo=(j/3)+(i/3)*3;
                if(board[i][j]!='.'){
                boolean isPresentRow=rowSet[i].contains(board[i][j]);
                boolean isPresentCol=colSet[j].contains(board[i][j]);
                boolean isPresentGrid=gridSet[gridNo].contains(board[i][j]);
                
            if(isPresentRow || isPresentCol || isPresentGrid){
                return false;
            }else{
                rowSet[i].add(board[i][j]);
                colSet[j].add(board[i][j]);
                gridSet[gridNo].add(board[i][j]);
            }
                }
        }
        }
        return true;
    }
}