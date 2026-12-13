class MedianFinder {
    private PriorityQueue<Integer> minHeap, maxHeap;
    public MedianFinder() {
        minHeap=new PriorityQueue<>();
        maxHeap=new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        maxHeap.offer(num);
        if(minHeap.size()>0 && maxHeap.peek()>minHeap.peek()){
            minHeap.offer(maxHeap.poll());
        }
        if(maxHeap.size()-minHeap.size()>1){
            minHeap.offer(maxHeap.poll());
        }
        if(minHeap.size()>maxHeap.size()){
            maxHeap.offer(minHeap.poll());
        }
    }
    
    public double findMedian() {
        if(minHeap.size()==maxHeap.size()){
            return ((maxHeap.peek()+minHeap.peek())/2.0);
        }
        return maxHeap.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */