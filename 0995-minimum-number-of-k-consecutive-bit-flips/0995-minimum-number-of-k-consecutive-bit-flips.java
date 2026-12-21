class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int [] flip = new int[n+1];
        int count = 0;
        int ans = 0;
        for(int i=0;i<n;i++){
            count+= flip[i];
            if((nums[i]^(count%2))==1){
                continue;
            }
            else{
                if(i+k-1>=n) return -1;
                ans++;
                count++;
                flip[i+k] = -1;
            }
        }
        return ans;
    }
}