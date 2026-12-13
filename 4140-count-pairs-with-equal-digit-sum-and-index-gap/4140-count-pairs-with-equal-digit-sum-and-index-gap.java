class Solution {
    int getDigitSum(int num){
        int sum = 0;
        while(num>0){
            sum += num%10;
            num /= 10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        HashMap<Integer,Integer> map = new HashMap<>();
        long ans = 0;
        int  n = nums.length;
        int last = n-1;
        for(int i=n-d;i>=0;i--){
            int currentSum = getDigitSum(nums[i]);
            ans += map.getOrDefault(currentSum,0);
            int lastSum = getDigitSum(nums[last--]);
            map.put(lastSum,map.getOrDefault(lastSum,0)+1);
        }
        return ans;

    }
}