class Solution {
    List<List<Integer>> subsets;
    int[] nums;
    public List<List<Integer>> subsets(int[] nums) {
        subsets=new ArrayList<>();
        this.nums=nums;
        List<Integer> subset=new ArrayList<>();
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
            backtrack(i+1, subset);
            subset.add(nums[i]);
            backtrack(i+1, subset);
            subset.remove(subset.size()-1);
        }
    }
}