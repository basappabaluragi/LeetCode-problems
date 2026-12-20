class Solution {
    public int trap(int[] height) {
        int i=0,j=height.length-1;
        int LeftM=height[i];
        int RightM=height[j];
        int water=0;
        while(i < j){
            if(LeftM < RightM){
                i++;
                LeftM=Math.max(LeftM,height[i]);
                water+=LeftM-height[i];
            }else{
                j--;
                RightM=Math.max(RightM,height[j]);
                water+=RightM-height[j];
            }
        }
        return water;
        
    }
}