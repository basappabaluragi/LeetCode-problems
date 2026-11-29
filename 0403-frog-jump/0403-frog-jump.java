class Solution {
    public boolean canCross(int[] stones) {
        int n=stones.length;
        if(stones[1] != 1){
            return false;
        }
        Map<Integer,Set<Integer>> dp=new HashMap<>();
        for(int stone:stones){
            dp.put(stone,new HashSet<>());
        }
        dp.get(0).add(0);

        for(int i=0;i<n;i++){
            int currentposition = stones[i];
            for(int jump:dp.get(currentposition)){
                for( int nextjump=jump-1;nextjump<=jump+1;nextjump++){
                    if(nextjump <=0){
                        continue;
                    }
                    int nextposition = currentposition + nextjump;
                    if(dp.containsKey(nextposition)){
                        dp.get(nextposition).add(nextjump);
                    }
                }
            }
        }
        return !dp.get(stones[n-1]).isEmpty();































        // int n = stones.length;
        // int prev2 = 0;
        // int prev1 = 0;
        // for(int i = 1; i < n; i++){
        //     int onejump = prev1 + Math.abs(stones[i]-stones[i-1]);

        //     int twojump=Integer.MAX_VALUE;

        //     if(i>1){
        //         twojump=prev2+Math.abs(stones[i]-stones[i-2]);
        //     }
        //     int cur=Math.min(onejump,twojump);

        //     prev2=prev1;
        //     prev1=cur;

        // }
        // return prev1;
    }
}