class MinStack {
    Stack<Integer> stack;
    Stack<Integer> auxStack;
    public MinStack() {
        this.stack=new Stack<>();
        this.auxStack=new Stack<>();
    }
    
    public void push(int value) {
        if(this.auxStack.size()==0 ||value<=this.auxStack.peek()){
            this.auxStack.push(value);
        }
        this.stack.push(value);
    }
    
    public void pop(){ 
    int removed=this.stack.pop();   if(removed==this.auxStack.peek()){
    
        this.auxStack.pop();
        }
    }
    
    public int top() {
        return this.stack.peek();
    }
    
    public int getMin() {
        return this.auxStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */