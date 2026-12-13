class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answer=new ArrayList<>();
        int N=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<N;i++){
            int target=-nums[i];
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            List<List<Integer>> pairs=twoSum(nums, i+1, target);
            for(List<Integer> pair: pairs){
                List<Integer> triplet=new ArrayList<>();
                triplet.add(nums[i]);
                triplet.add(pair.get(0));
                triplet.add(pair.get(1));
                answer.add(triplet);
            }
        }
        return answer;
    }
    private List<List<Integer>> twoSum(int[] nums, int start, int target){
        int f=start, s=nums.length-1, end=nums.length-1;
        List<List<Integer>> pairs=new ArrayList<>();
        while(f<s){
            if(f>start && nums[f]==nums[f-1]){
                f++;
                continue;
            }
            if(s<end && nums[s]==nums[s+1]){
                s--;
                continue;
            }
            if(nums[f]+nums[s]>target){
                s--;
            }
            else if(nums[f]+nums[s]<target){
                f++;
            }
            else{
                List<Integer> pair=new ArrayList<>();
                pair.add(nums[f]);
                pair.add(nums[s]);
                pairs.add(pair);
                f++;
                s--;
            }
        }
        return pairs;
    }
}