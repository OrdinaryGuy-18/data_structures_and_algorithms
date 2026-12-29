class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int seconds=0;
        Queue<Integer> queue=new ArrayDeque<>();
        for(int counter=0;counter<tickets.length;counter++) queue.offer(counter);

        while(tickets[k]!=0){
                tickets[queue.peek()]--;
                if(tickets[queue.peek()]==0) queue.poll();
                else queue.offer(queue.poll());
            seconds++;
        }
        return seconds;
    }
}