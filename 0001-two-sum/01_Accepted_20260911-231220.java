class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int key=target-nums[i];
            if(map.containsKey(key)){
                int res=map.get(key);
                return new int[]{i, res};
            }else{
                map.put(nums[i], i);
            }
        }
        return new int[]{};
}
}