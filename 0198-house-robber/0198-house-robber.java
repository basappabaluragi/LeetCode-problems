class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int prev2 = 0;
        int prev1 = 0;

        for(int i = 0;i < n; i++){
            int pick = nums[i]+prev2;
            int notpick = prev1;

            int cur = Math.max(pick,notpick);
            prev2 = prev1;
            prev1 = cur; 
        }
        return prev1;
    }
}