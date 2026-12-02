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

        for(int i = 0; i < r; i++){
            int sum = rec(0, i, matrix, dp);
            min = Math.min(min, sum);
        }

        return min;
    }

    private int rec(int r, int c, int[][] matrix, Integer[][] dp){
        if(dp[r][c]  != null )return dp[r][c];
        
        int[] arr = {-1,0,1};
        int minSum = Integer.MAX_VALUE;
        int nr = r + 1;

        for ( int i : arr){
            int nc = c + i;
            
            if(nr < matrix.length && nc >= 0 && nc < matrix[0].length){
                int tSum = rec(nr, nc, matrix, dp);
                minSum = Math.min(tSum, minSum);
            }
        }
        if(minSum == Integer.MAX_VALUE) minSum = 0;
        return  dp[r][c] = minSum + matrix[r][c];
    }
}
