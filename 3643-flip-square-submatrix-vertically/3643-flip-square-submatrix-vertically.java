class Solution {
    public int[][] reverseSubmatrix(int[][] grid, int x, int y, int k) {
        for (int col = y; col < y + k; col++) {
            for (int offset = 0; offset < k / 2; offset++) {
                int top = x + offset;
                int bottom = x + k - 1 - offset;

                int temp = grid[top][col];
                grid[top][col] = grid[bottom][col];
                grid[bottom][col] = temp;
            }
        }
        return grid;
    }
}