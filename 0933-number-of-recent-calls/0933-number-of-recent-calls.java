class RecentCounter {
    Queue<Integer> requests;
    public RecentCounter() {
        requests=new ArrayDeque<>();
    }
    
    public int ping(int t) {
        requests.offer(t);
        int leftRange=t-3000;
        int rightRange=t;
        int totalReqs=0;
        for(Integer request:requests){
            if(request>=leftRange && request<=rightRange) totalReqs++;
        }
        return totalReqs;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */