class Solution {
    public int subarraySum(int[] nums, int k) {
        //prefix sum calculation
        Map<Integer, Integer> map=new HashMap<>();
        int[] prefSum=new int[nums.length];
        int n=nums.length, count=0;
        prefSum[0]=nums[0];
        for(int i=1;i<n;i++){
            prefSum[i]=prefSum[i-1]+nums[i];
        }
        //main body(finding the other prefix sum value index)
        for(int j=0;j<n;j++){
            if(k==prefSum[j]){
                count++;
            }
            int key=prefSum[j]-k;
            if(map.containsKey(key)){
                count=map.get(key)+count;
            }
             map.put(prefSum[j], map.getOrDefault(prefSum[j], 0)+1);           
        }
        return count;
    }
}