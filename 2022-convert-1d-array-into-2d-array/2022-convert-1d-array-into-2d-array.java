class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
        int[][] result = new int[0][0];
        if (m * n != original.length)
            return result;
        result = new int[m][n];

        for (int idx = 0; idx < original.length; idx++) {
            result[idx / n][idx % n] = original[idx];
        }
        return result;

    }
}