class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> permute(int[] nums) {
        ans=new ArrayList<>();
        permuteS(nums, 0);
        return ans;
    }
    public void permuteS(int[] nums, int i){
        if(i==nums.length){
            List<Integer> list = new ArrayList<>();
            for (int num : nums) {
                list.add(num);
            }
            ans.add(list);
            return;
        }
        for(int idx=i;idx<nums.length;idx++){
            int temp=nums[idx];
            nums[idx]=nums[i];
            nums[i]=temp;
            permuteS(nums, i+1);
            temp=nums[idx];
            nums[idx]=nums[i];
            nums[i]=temp;
        }
    }
}