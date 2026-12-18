class Solution {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        int max = 0;
        int left = 0;
        long costsum = 0;
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0;i<chargeTimes.length;i++){
            int num  = chargeTimes[i];
            while(!dq.isEmpty()&&(num>=chargeTimes[dq.peekLast()])){
                dq.pollLast();
            }
            dq.offerLast(i);
            costsum+= runningCosts[i];
            while(dq.peekFirst()<left) dq.pollFirst();
            while(!dq.isEmpty()&&(chargeTimes[dq.peekFirst()]+(i-left+1)*costsum)>budget){
                costsum-=runningCosts[left++];
                if(dq.peekFirst()<left){
                    dq.pollFirst();
                }
            }
            max = Math.max(max,i-left+1);

        }
        return max;
    }
}