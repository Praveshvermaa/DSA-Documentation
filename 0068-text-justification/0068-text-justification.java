class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
       // List<List<StringBuilder>> ans = new ArrayList<>();
         List<String> res = new ArrayList<>();
        int i = 0;
        int len = 0;
        List<StringBuilder> curr = new ArrayList<>();

        while (i < words.length) {
            if (len + words[i].length() > maxWidth) {
                helper(curr, res, len, maxWidth);
                curr = new ArrayList<>();
                len = 0;
                curr.add(new StringBuilder(words[i]));
                len += words[i].length();

                if (len + 1 > maxWidth) {
                    helper(curr, res, len, maxWidth);
                    curr = new ArrayList<>();
                    len = 0;
                } else {
                    curr.get(curr.size() - 1).append(" ");
                    len++;
                }
            } else {
                curr.add(new StringBuilder(words[i]));
                len += words[i].length();

                if (len + 1 > maxWidth) {
                    helper(curr, res, len, maxWidth);
                    curr = new ArrayList<>();
                    len = 0;
                } else {
                    curr.get(curr.size() - 1).append(" ");
                    len++;
                }
            }
            i++;
        }

        if (curr.size() != 0) {
            int rem = maxWidth - len;
            while (rem > 0) {
                curr.get(curr.size() - 1).append(" ");
                rem--;
            }
            res.add(String.join("", curr));
        }

        return res;
    }

    public void helper(List<StringBuilder> curr, List<String> res, int len, int max) {
        int rem = max - len;
        int ind = 0;
        int currlength = curr.size() - 1;
        if(currlength==0) currlength++;
        StringBuilder temp = curr.get(curr.size() - 1);

        if (temp.charAt(temp.length() - 1) == ' ') {
            rem++;
            temp.setLength(temp.length()-1);
        }

        while (rem > 0) {
            curr.get(ind % currlength).append(" ");
            ind++;
            rem--;
        }

        res.add(String.join("", curr));
    }

}