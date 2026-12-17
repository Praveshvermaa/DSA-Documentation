class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        int n = nums.length;
        int w = valueDiff+1;
        int left = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int bucketid = nums[i]>=0?nums[i]/w:((nums[i]+1)/w)-1;

            if(map.containsKey(bucketid)||
            (map.containsKey(bucketid-1)&&nums[i]-map.get(bucketid-1)<=valueDiff)||
             (map.containsKey(bucketid+1)&&map.get(bucketid+1)-nums[i]<=valueDiff)
            ){
                return true;
            }
            map.put(bucketid,nums[i]);
            if(i-left>=indexDiff){
                int bi = nums[left]>=0?nums[left]/w:((nums[left]+1)/w)-1;
                map.remove(bi);
                left++;
            }
        }
        return false;
    }

}