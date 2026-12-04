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
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];

        Arrays.fill(buy, Integer.MIN_VALUE);

        for (int price : p) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - price);
                sell[j] = Math.max(sell[j], buy[j] + price);
            }
        }

        return sell[k];
        
    }
}

