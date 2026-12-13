class Solution {
    public int maxSubArray(int[] nums) {
        int res=-99999999, sum=0, i=0;
        while(i<nums.length){
            sum+=nums[i];
            res=Math.max(res, sum);
            if(sum<0){
                sum=0;
            }
            i++;
        }
        return res;
    }
}