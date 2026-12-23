//Optimal Solution
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq = new int[128];

        for(char ch : magazine.toCharArray())
            freq[ch - '0']++;

        for(char ch : ransomNote.toCharArray())
            freq[ch - '0']--;

        for(int f : freq) {
            if(f < 0)
                return false;
        }

        return true;
    }
}