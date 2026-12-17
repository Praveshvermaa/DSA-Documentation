class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        int n = nums.length;
        int left = 0;
        TreeMap<Integer,Integer> map = new TreeMap<>();
        for(int i=0;i<n;i++){
            int target = nums[i]-valueDiff;
            Integer ceiling = map.ceilingKey(target);
            if(ceiling!=null&&ceiling<=nums[i]+valueDiff){
                return true;
            }
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(i-left>=indexDiff){
                int freq = map.get(nums[left]);
                if(freq==1) map.remove(nums[left]);
                else map.put(nums[left],freq-1);
                left++;
            }
        }
        return false;
    }

}