class Solution {
    public int search(int[] nums, int target) {
        int por=findPor(nums);
        int pos=-1;
        if(por!=0 && target>=nums[0]){
            pos=binarySearch(nums, 0, por-1, target);
        }else{
            pos=binarySearch(nums, por, nums.length-1, target);
        }
        return pos;
    }
    private int binarySearch(int[] nums, int start, int end, int target){
        int ans=-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(nums[mid]>target){
                end=mid-1;
            }else if(nums[mid]<target){
                start=mid+1;
            }else{
                ans=mid;
                break;
            }
        }
        return ans;
    }
    private int findPor(int[] nums){
        int start=0, end=nums.length-1, ans=0;
        if(nums[start]<=nums[end]){
            return 0;
        }
        while(start<=end){
            int mid=(start+end)/2;
            if(nums[mid]>=nums[0]){
                start=mid+1;
            }else if(nums[mid]<nums[0]){
                ans=mid;
                end=mid-1;
            }
        }
        return ans;
    }
}