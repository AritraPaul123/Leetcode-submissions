class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack=new Stack<>();
        Map<Integer, Integer> map=new HashMap<>();
        stack.push(0);
        for(int i=1;i<nums2.length;i++){
            while(stack.size()>0 && nums2[stack.peek()]<nums2[i]){
                map.put(nums2[stack.peek()], nums2[i]);
                stack.pop();
            }
            stack.push(i);
        }
        while(stack.size()>0){
            map.put(nums2[stack.pop()], -1);
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);
        }
        return ans;
}
}