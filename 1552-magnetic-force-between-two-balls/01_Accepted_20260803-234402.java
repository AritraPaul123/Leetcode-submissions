class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n=position.length;
        int start=1, end=position[n-1]-position[0], ans=1;
        while(start<=end){
            int mid=(start+end)/2;
            if(isPositionPossible(position, m, mid)){
                ans=mid;
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
    private boolean isPositionPossible(int[] position, int m, int distance){
        int noOfBallsPlaced=1;
        int lastBallPlaced=position[0];
        for(int i=1;i<position.length;i++){
            if(position[i]-lastBallPlaced>=distance){
                noOfBallsPlaced++;
                lastBallPlaced=position[i];
            if(noOfBallsPlaced==m){
                return true;
            }
        }
}
return false;
}
}