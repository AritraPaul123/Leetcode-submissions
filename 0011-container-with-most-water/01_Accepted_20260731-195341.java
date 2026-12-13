class Solution {
    public int maxArea(int[] height) {
        int left=0, right=height.length-1;
        int area=0, ans=0;
        while(left<right){
            int width=right-left;
            int height1=Math.min(height[right], height[left]);
            area=width*height1;
            ans=Math.max(ans, area);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return ans;
    }
}