class Solution {
    public int minFallingPathSum(int[][] matrix) {
        if(matrix == null || matrix.length == 0 ) return 0;

        int r = matrix.length;
        int c = matrix[0].length;
        int min = Integer.MAX_VALUE;
        if(r == 1){
            for(int i : matrix[0]){
                min = Math.min(i, min);
            }
            return min;
        }

        Integer[][] dp = new Integer[r][c];
        for(int i = 0; i < c; i++){
            dp[r-1][i] = matrix[r-1][i];
        }

        int[] arr = {-1,0,1};
        int nr = r + 1;
        for(int i = r - 2; i >= 0; i--){
            for(int j = 0; j < c; j++){
                int minSum = Integer.MAX_VALUE;

                for(int d: arr){
                    int nc = j + d;

                    if(nc >= 0 && nc <matrix[0].length){
                        minSum = Math.min(minSum, dp[i+1][nc]);
                    }
                }
                dp[i][j] = matrix[i][j] + minSum;
            }
        }

        int ans= Integer.MAX_VALUE;
        for(int i : dp[0]){
            ans = Math.min(ans, i);
        }

        return ans;
    }
}        
// SC O(M * N)
// TC O(M * N)