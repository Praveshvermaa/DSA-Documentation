class Solution {
     HashSet<Integer> set = new HashSet<>();
     HashMap<Integer,Integer> map = new HashMap<>();
     int bound;
    public Solution(int n, int[] blacklist) {
        for(int e:blacklist){
            set.add(e);
        }
        bound = n-blacklist.length;
        int last = n-1;
        for(int e:blacklist){
            if(e<bound){
                while(set.contains(last)){
                    last--;
                }
            map.put(e,last);
            last--;
            }
            
        }
    }
    
    public int pick() {
        int ran = (int)(Math.random()*(bound));
       return map.getOrDefault(ran,ran);
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(n, blacklist);
 * int param_1 = obj.pick();
 */