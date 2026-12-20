class Solution {
    public int minOperations(int[] nums) {
        int fliptimes = 0;
        for(int i=0;i<nums.length;i++){
            if((nums[i]^(fliptimes%2))==1) continue;
            else{
                fliptimes++;
            }
        }
        return fliptimes;
    }
}