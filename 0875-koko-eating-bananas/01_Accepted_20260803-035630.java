class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start=1, end=maxElement(piles), ans=0;
        while(start<=end){
            int speed=(start+end)/2;
            int noOfHrs=calculateHours(piles, speed);
            if(noOfHrs<=h){
                ans=speed;
                end=speed-1;
            }else{
                start=speed+1;
            }
        }
        return ans;
    }
    private int maxElement(int[] piles){
        int max=piles[0];
        for(int pile:piles){
            max=Math.max(max, pile);
        }
        return max;
    }
    private int calculateHours(int[] piles, int speed){
        int noOfHrs=0;
        for(int pile: piles){
            noOfHrs+=Math.ceil((pile+0.0)/speed);
        }
        return noOfHrs;
    }
}