class Solution {
    List<List<Integer>> ans;
    Set<List<Integer>> set;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        set = new HashSet<>();
        ans=new ArrayList<>();
        List<Integer> comb=new ArrayList<>();
        cs(candidates, 0, target, comb);
        return ans;
    }
    void cs(int[] candidates, int i, int target, List<Integer> comb){
        if(target<0 || i==candidates.length){
            return;
        }
        if(target==0){
            if(!set.contains(comb)){
                set.add(new ArrayList<>(comb));
                ans.add(new ArrayList<>(comb));
            }
            return;
        }
        comb.add(candidates[i]);
        cs(candidates, i+1, target-candidates[i], comb);
        cs(candidates, i, target-candidates[i], comb);
        comb.remove(comb.size()-1);
        cs(candidates, i+1, target, comb);
    }
}