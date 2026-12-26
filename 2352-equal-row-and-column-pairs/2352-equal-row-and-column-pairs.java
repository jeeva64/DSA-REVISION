//Brute Force Solution
class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length, result = 0;

        for(int row = 0; row < n; row++) {
            for(int col = 0; col < n; col++) {
                boolean isValid = true;

                for(int k = 0; k < n; k++) {
                    if(grid[row][k] != grid[k][col]) {
                        isValid = false;
                        break;
                    }
                }
                if(isValid)
                    result++;
            }
        }
        return result;
    }
}