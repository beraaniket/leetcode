class Solution {
    public int countPyramids(int[][] grid) {
        int result = countInvertedPyramids(grid);

        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }

        result += countInvertedPyramids(reversed);

        return result;
    }
    private int countInvertedPyramids(int[][] original){
        int row = original.length;
        int col = original[0].length;

        int[][] grid = new int[row][];
        for (int i = 0; i < row; i++) {
            grid[i] = original[i].clone();
        }

        int result = 0;

        for(int i = 1; i < row; i++){
            for(int j = 1; j < col - 1; j++){
                if(grid[i][j] == 1 && grid[i - 1][j] >= 1){
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }
        return result;
    }
}