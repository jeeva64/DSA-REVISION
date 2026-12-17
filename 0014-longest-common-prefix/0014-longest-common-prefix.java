//Optimal Solution
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0)      return "";
        String prefix = strs[0];

        for(int i = 1; i < strs.length; i++) {
            //indexOf() returns 0 on first char(substring) is same
            while(strs[i].indexOf(prefix) != 0) 
                prefix = prefix.substring(0, prefix.length() - 1);
        }
        return prefix;
    }
}