class Solution {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        List<String> ans = new ArrayList<>();
        HashSet<String> set = new HashSet<>(Arrays.asList(words));
        for(String s:words){
            set.remove(s);
            int n = s.length();
            boolean [] dp = new boolean[n+1];
            dp[0] = true;
            for(int i=1;i<=n;i++){
                for(int j=0;j<i;j++){
                    if(dp[j]&&set.contains(s.substring(j,i))){
                        dp[i] = true;
                        break;
                    }
                }

            }
            if(dp[n]){
                ans.add(s);
            }
            set.add(s);
        }

        return ans;
    }
}