class Solution {
    public void sortColors(int[] nums) {
        int l=0,mid=0,high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                nums[mid]=nums[l];
                nums[l]=0;
                mid++;
                l++;
            }else if(nums[mid]==1){
                mid++;
            
            }else{
                nums[mid]=nums[high];
                nums[high]=2;
                high--;
            }

        }
        
    }
}