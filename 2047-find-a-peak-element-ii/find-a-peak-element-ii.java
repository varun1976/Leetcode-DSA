
class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = m - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            // Find maximum element in middle row
            int col = 0;
            for (int j = 1; j < n; j++) {
                if (mat[mid][j] > mat[mid][col]) {
                    col = j;
                }
            }
            // Compare with bottom element
            if (mat[mid][col] > mat[mid + 1][col]) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        // Find maximum element in the peak row
        int col = 0;

        for (int j = 1; j < n; j++) {
            if (mat[low][j] > mat[low][col]) {
                col = j;
            }
        }
        return new int[]{low, col};
    }
}