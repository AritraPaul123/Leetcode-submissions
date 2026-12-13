class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack=new Stack<>();
        int[] ans=new int[nums.length];
        stack.push(0);
        for(int i=1;i<nums.length;i++){
            while(stack.size()>0 && nums[i]>nums[stack.peek()]){
                ans[stack.peek()]=nums[i];
                stack.pop();
            }
            stack.push(i);
        }
        for(int i=0;i<nums.length;i++){
            while(stack.size()>0 && nums[i]>nums[stack.peek()]){
                ans[stack.peek()]=nums[i];
                stack.pop();
            }
        }
        while(!stack.isEmpty()){
            ans[stack.pop()]=-1;
        }
        return ans;
    }
}