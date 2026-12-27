class Solution {
    public long findPermutationDifference(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();
        //stroning ind
        int [] next = new int[26];
        long sum = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int j = next[ch-'a'];
            while(t.charAt(j)!=ch){
                j++;
            }
            sum+= Math.abs(i-j);
            next[ch-'a'] = j+1;
        }
        return sum;
    }
}