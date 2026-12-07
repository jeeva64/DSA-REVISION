//Optimal Solution : Two Pointers
class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0, n = s.length();

        while(i < n) {
            //Gets First char of Word
            while(i < n && s.charAt(i) == ' ')
                i++;
            if(i >= n)  break;
            
            //Gets Next Space after word
            j = i + 1;
            while(j < n && s.charAt(j) != ' ')
                j++;

            String word = s.substring(i, j);
            if(sb.length() == 0)
                sb.append(word);
            else
                sb.insert(0, word + " ");

            //Jumps to Next Word after space j
            i = j + 1;
        }
        return sb.toString();
    }
}