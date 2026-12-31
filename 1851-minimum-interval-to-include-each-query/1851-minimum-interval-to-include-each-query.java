class Solution {
    public int[] minInterval(int[][] intervals, int[] q) {
        Arrays.sort(intervals,(a,b)->{
            if(a[0]==b[0]){
                return Integer.compare(a[1],b[1]);
            }
            return Integer.compare(a[0],b[0]);
        });
        int [] queries  = q.clone();
        Arrays.sort(queries);
        HashMap<Integer,Integer> map = new HashMap<>();
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1]-a[0],b[1]-b[0]));
        int n = queries.length;
        int [] ans = new int[n];
        int ind = 0;
        for(int i=0;i<n;i++){
            int num = queries[i];
            while(ind<intervals.length&&intervals[ind][0]<=num){
                pq.offer(new int[]{intervals[ind][0],intervals[ind][1]});
                ind++;
            }
            while(!pq.isEmpty()&&pq.peek()[1]<num){
                pq.poll();
            }
            if(pq.isEmpty()) map.put(queries[i],-1);
            else map.put(queries[i],pq.peek()[1]-pq.peek()[0]+1);
        }
        for(int i=0;i<q.length;i++){
            ans[i] = map.get(q[i]);
        }
        return ans;
    }
}