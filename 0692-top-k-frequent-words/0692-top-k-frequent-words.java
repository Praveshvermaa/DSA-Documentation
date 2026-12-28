class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String e:words){
            map.put(e,map.getOrDefault(e,0)+1);
        }
        PriorityQueue<String> pq = new PriorityQueue<>((a,b)->{
            if (map.get(a).equals(map.get(b))){
                return b.compareTo(a);
            }
            else{
                return Integer.compare(map.get(a),map.get(b));
            }
        });
        for(String key:map.keySet()){
            pq.offer(key);
            if(pq.size()>k){
                pq.poll();
            }
        }
        List<String> ans = new ArrayList<>();
        while(!pq.isEmpty()){
            ans.add(pq.poll());
        }
        Collections.reverse(ans);
        return ans;
    }
}