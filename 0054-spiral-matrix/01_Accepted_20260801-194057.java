class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int dir=0, top=0, right=n-1, bottom=m-1, left=0;
        List<Integer> ans=new ArrayList<>();
        while(top<=bottom && left<=right){
            switch(dir){
                case 0: for(int j=left;j<=right;j++){
                            ans.add(matrix[top][j]);
                        }
                        top++;
                        dir=1;
                        break;
                case 1: for(int i=top;i<=bottom;i++){
                            ans.add(matrix[i][right]);
                            
                        }
                        right--;
                            dir=2;
                        break;
                case 2: for(int j=right;j>=left;j--){
                            ans.add(matrix[bottom][j]);
                        }
                        dir=3;
                        bottom--;
                        break;
                case 3: for(int i=bottom;i>=top;i--){
                            ans.add(matrix[i][left]);
                        }
                            left++;
                            dir=0;
                        break;
                default:
                        break;            
            }
        }
        return ans;
    }
}