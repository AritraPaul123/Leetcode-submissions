class KthLargest {
    int k;
    private PriorityQueue<Integer> minHeap;
    public KthLargest(int k, int[] nums) {
        minHeap=new PriorityQueue<>();
        this.k=k;
        for(int num: nums){
            add(num);
        }
    }
    
    public int add(int val) {
        if(minHeap.size()<this.k){
            minHeap.offer(val);
        }else if(minHeap.peek()<val){
            minHeap.offer(val);
            minHeap.poll();
        }
        return minHeap.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */