class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int [][] merge = new int[n][2];
        for(int i=0;i<n;i++){
            merge[i][0] = efficiency[i];
            merge[i][1] = speed[i];
        }
        Arrays.sort(merge,(a,b)->Integer.compare(b[0],a[0]));
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        long sum = 0;
        long max = -1;
        int mod = (int)1e9+7;
        for(int i=0;i<n;i++){
            int curr_speed = merge[i][1];
            int curr_efficiency = merge[i][0];
            sum +=   curr_speed;
            pq.offer(curr_speed);
            if(pq.size()>k){
                sum-=pq.poll();
            }
            max = Math.max(max,(sum*curr_efficiency*1l));
        }
        return (int)(max%mod);
    }
}