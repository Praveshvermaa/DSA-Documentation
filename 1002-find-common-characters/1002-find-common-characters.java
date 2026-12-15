class Solution {
    public List<String> commonChars(String[] words) {
        ArrayList<int[]> list = new ArrayList<>();
        int n = words.length;
        for(int i=0;i<n;i++){
            int [] freq = new int[26];
            for(char ch: words[i].toCharArray()){
                freq[ch-'a']++;
            }
            list.add(freq);
        }
        List<String> ans = new ArrayList<>();
        int i = 0;
        while(i<26){
             boolean check= true;
            if(list.get(0)[i]!=0){
                for(int j=1;j<n;j++){
                    if(list.get(j)[i]!=0){
                        list.get(j)[i]--;
                    }
                    else{
                        check = false;
                        break;
                    }
                }
                if(check){
                    ans.add(String.valueOf((char)(i+'a')));
                    list.get(0)[i]--;
                }
                else{
                    i++;
                }
            }
            else{
                i++;
            }
        }
        return ans;
    }
}