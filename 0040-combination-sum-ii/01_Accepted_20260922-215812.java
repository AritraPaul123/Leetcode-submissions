class Solution {
    Set<List<Integer>> ans;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ans=new HashSet<>();
        List<Integer> comb=new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates, 0, target, comb);
        List<List<Integer>> ans2=new ArrayList<>(ans);
        return ans2;
    }
    void solve(int[] candidates, int i, int target, List<Integer> comb){
        if(target==0){
            ans.add(new ArrayList<>(comb));
            return;
        }
        if(i==candidates.length || target<0){
            return;
        }
        for(int j=i;j<candidates.length;j++){
            if(j>i && candidates[j]==candidates[j-1]){
                continue;
            }
            comb.add(candidates[j]);
            solve(candidates, j+1, target-candidates[j], comb);
            comb.remove(comb.size()-1);
        }
    }
}