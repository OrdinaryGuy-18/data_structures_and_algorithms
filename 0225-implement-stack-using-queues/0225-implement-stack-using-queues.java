class MyStack {
    Queue<Integer> myQueue;
    Queue<Integer> tempQueue;

    public MyStack() {
        myQueue=new LinkedList<>();
        tempQueue=new LinkedList<>();
    }
    
    public void push(int x) {
        if(myQueue.isEmpty()) myQueue.offer(x);
        else{
            while(!myQueue.isEmpty()) tempQueue.offer(myQueue.poll());
            myQueue.offer(x);
            while(!tempQueue.isEmpty()) myQueue.offer(tempQueue.poll());
        }
    }
    
    public int pop() {
        return myQueue.poll();
    }
    
    public int top() {
        return myQueue.peek();
    }
    
    public boolean empty() {
        return myQueue.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */