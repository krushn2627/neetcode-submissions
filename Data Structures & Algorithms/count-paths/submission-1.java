class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i = 0; i < m; i++){
            dp[i][n-1] = 1;
        }
        for(int i = 0; i < n; i++){
            dp[m-1][i] = 1;
        }

        for(int i = m-2; i >= 0; i--){
            for(int j = n-2; j >= 0; j--){
                dp[i][j] = dp[i+1][j] + dp[i][j+1];
            }
        }

        return dp[0][0];        
    }
    // public int uniquePaths(int m, int n) {
    //     int[][] dp = new int[m][n];
    //     for(int[] d: dp){
    //         Arrays.fill(d, -1);
    //     }

    //     return rec(m-1, n-1, dp);
    // }

    // private int rec(int m, int n, int[][] dp){
    //     if(m < 0 || n < 0) return 0;
    //     if(m == 0 && n == 0) return 1;

    //     if(dp[m][n] != -1) return dp[m][n];

    //     return dp[m][n] = rec(m-1, n, dp) + rec(m, n-1, dp);
    //     // TC O(m*n)
    //     // SC O(m*n)
    // }
}
