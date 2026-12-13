/**
 * @param {number[][]} moves
 * @return {string}
 */
let patterns = [
  [[0,0],[0,1],[0,2]],
  [[1,0],[1,1],[1,2]],
  [[2,0],[2,1],[2,2]],
  [[0,0],[1,0],[2,0]],
  [[0,1],[1,1],[2,1]],
  [[0,2],[1,2],[2,2]],
  [[0,0],[1,1],[2,2]],
  [[0,2],[1,1],[2,0]],
];

var checkWin=(grid)=>{
    for(let pattern of patterns){
        let pos1=grid[pattern[0][0]][pattern[0][1]];
        let pos2=grid[pattern[1][0]][pattern[1][1]];
        let pos3=grid[pattern[2][0]][pattern[2][1]];
            if(pos1===pos2 && pos2===pos3  && pos1!==undefined && pos2!==undefined && pos3!==undefined){
                return pos1 === 'X' ? 'A' : 'B';
            }
    }
    return null;
}

var tictactoe = function(moves) {
    let grid=Array.from({ length: 3 }, () => Array(3).fill(undefined));
    let count=0;
    let i;
    let result;
    for(i=0; i<moves.length; i++){
         (i%2==0) ? grid[moves[i][0]][moves[i][1]]='X' : grid[moves[i][0]][moves[i][1]]='O';
    }
    result=checkWin(grid);
    if(result){
        return result;
    }
    return i===9 ? 'Draw' : 'Pending';
};