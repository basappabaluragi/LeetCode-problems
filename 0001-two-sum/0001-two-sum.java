class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mp.get(target-nums[i])==null){
                mp.put(nums[i],i);
            }else{
                return new int[] {i,mp.get(target-nums[i])};
            }
        }
        return new int[]{};
    }
}