class MyCircularQueue {
    int[] queue;
    int front,rear,k;

    public MyCircularQueue(int k) {
        queue=new int[k];
        front=-1;
        rear=-1;
        this.k=k;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;
        if(rear==-1) front++;
        if(rear<=k-2){
            queue[++rear]=value;
        }
        else{
            rear=0;
            queue[rear]=value;
        }
        return true;

    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
         if(front==rear){
                front=-1;
                rear=-1;
        }
        else if(front<=k-2){                      
            front++;
        }
        else front=0;
        return true;
    }
    
    public int Front() {
        return isEmpty()?-1:queue[front];
    }
    
    public int Rear() {
        return isEmpty()?-1:queue[rear];
    }
    
    public boolean isEmpty() {
        if(front==rear && front==-1 && rear==-1) return true;
        return false;
    }
    
    public boolean isFull() {
        if((front==0 && rear==k-1) || (rear==front-1)) return true;
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */