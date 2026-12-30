class RecentCounter {
    Queue<Integer> requests;
    int size;
    public RecentCounter() {
        requests=new ArrayDeque<>();
        size=0;
    }
    
    public int ping(int t) {
        requests.offer(t);
        size++;
        int leftRange=t-3000;
        while(requests.peek()<leftRange){
            requests.poll();
            size--;
        }
        return size;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */