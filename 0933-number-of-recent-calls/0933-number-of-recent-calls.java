class RecentCounter {
    Queue<Integer> requests;
    public RecentCounter() {
        requests=new ArrayDeque<>();
    }
    
    public int ping(int t) {
        requests.offer(t);
        int leftRange=t-3000;
        while(!requests.isEmpty() && requests.peek()<leftRange) requests.poll();
        return requests.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */