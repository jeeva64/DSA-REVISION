//Optimal Solution
class Solution {
    public String capitalizeTitle(String title) {
        StringBuilder result = new StringBuilder();
        for(String word : title.split(" ")) {
            if(word.length() <= 2) 
                word =  word.toLowerCase();
            if(word.length() > 2) 
                word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
               
            if(result.length() > 0)
                result.append(" ");
            result.append(word);
        }   
        return result.toString();
    }
}