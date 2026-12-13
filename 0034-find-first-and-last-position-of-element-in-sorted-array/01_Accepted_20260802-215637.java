class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans=new int[2];
        ans[0]=searchLeft(nums, target);
        ans[1]=searchRight(nums, target);
        return ans;
    }
    private int searchLeft(int[] nums, int target){
        int start=0, end=nums.length-1, ans=-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(nums[mid]>target){
                end=mid-1;
            }else if(nums[mid]<target){
                start=mid+1;
            }else{
                ans=mid;
                end=mid-1;
            }
        }
        return ans;
    }
    private int searchRight(int[] nums, int target){
        int start=0, end=nums.length-1, ans=-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(nums[mid]>target){
                end=mid-1;
            }else if(nums[mid]<target){
                start=mid+1;
            }else{
                ans=mid;
                start=mid+1;
            }
        }
        return ans;
    }
}