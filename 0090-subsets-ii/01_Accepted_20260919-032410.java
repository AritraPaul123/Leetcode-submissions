class Solution {
    List<List<Integer>> subsets;
    int[] nums;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        subsets=new ArrayList<>();
        this.nums=nums;
        List<Integer> subset=new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, subset);
        return this.subsets;
    }
    public void backtrack(int i, List<Integer> subset){
        List<Integer> ans=new ArrayList<>();
        if(i==nums.length){
            for(int num: subset){
                ans.add(num);
            }
            subsets.add(ans);
        }else{
            subset.add(nums[i]);
            backtrack(i+1, subset);
            subset.remove(subset.size()-1);
            int idx=i+1;
            while(idx<nums.length && nums[idx]==nums[i]){
                idx++;
            }
            backtrack(idx, subset);
        }
    }
}