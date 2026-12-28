class Solution {
    public int[] twoSum(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
        
            if (seen.contains( target - nums[i])) {
                
                for (int j = 0; j < i; j++) {
                    if (nums[j] ==  target - nums[i]) {
                        return new int[] { j, i };
                    }
                }
            }

            seen.add(nums[i]);
        }

        return new int[] {};
    }
}

  