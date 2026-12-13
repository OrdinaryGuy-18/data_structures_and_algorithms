class MinStack {
    Deque<Integer> myStack;
    Deque<Integer> minStack;
    public MinStack() {
        myStack=new ArrayDeque<>();
        minStack=new ArrayDeque<>();
    }
    
    public void push(int value) {
        myStack.push(value);
        if(!minStack.isEmpty() && value<minStack.peek()) minStack.push(value);
        else if(!minStack.isEmpty()) minStack.push(minStack.peek());
        else minStack.push(value);
    }
    
    public void pop() {
        int removed=myStack.pop();
         minStack.pop();
        
    }
    
    public int top() {
        return myStack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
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