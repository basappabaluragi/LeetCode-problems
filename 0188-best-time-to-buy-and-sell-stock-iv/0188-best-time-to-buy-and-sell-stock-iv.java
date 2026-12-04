class Solution {
    public int maxProfit(int k, int[] p) {
        int n=p.length;
        if(n==0||k==0){
            return 0;
        }
        if(k>=n/2){
            int profit=0;
            for(int i=1;i<n;i++){
                if(p[i] > p[i-1]){
                    profit+=p[i]-p[i-1];
                }
            }
            return profit;
        }
        int[][] dp= new int[k+1][n];
        for(int i=1;i<=k;i++){
            int maxdiff=-p[0];
            for(int j=1;j<n;j++){
                dp[i][j]=Math.max(dp[i][j-1],p[j]+maxdiff);
                maxdiff=Math.max(maxdiff,dp[i-1][j]-p[j]);
            }
        }
        return dp[k][n-1];
        
    }
}

