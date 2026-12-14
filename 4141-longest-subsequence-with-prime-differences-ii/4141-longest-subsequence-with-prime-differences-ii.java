class Solution {
    static int [] primes = new int[10000001];
    static void calculatePrime(){
        Arrays.fill(primes,1);
        primes[0] = primes[1] = 0;
        for(int i=2;i*i<=10000000;i++){
            if(primes[i]==1){
                for(int j=i*i;j<=10000000;j+=i){
                    primes[j]=0;
                }
            }
        }
    }
    static{
        calculatePrime();
    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int [] dp = new int[n];
        Arrays.fill(dp,1);
        int max = 1;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(primes[Math.abs(nums[j]-nums[i])]==1){
                    dp[i] = Math.max(dp[i],dp[j]+1);
                    max = Math.max(max,dp[i]);
                }
            }
        }
        return max;
    }
}