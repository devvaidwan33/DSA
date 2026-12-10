class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int leftmax=0;
        int rightmax=0;
        int totalWater=0;
        while(left<=right){
            if(height[left]<height[right]){
                if(height[left]<leftmax){
                    totalWater=totalWater+leftmax-height[left];
                    left++;
                }else{
                    leftmax=height[left];
                    left++;
                }
            }
            else{
                if(height[right]<rightmax){
                    totalWater=totalWater+rightmax-height[right];
                    right--;
                }else{

                    rightmax=height[right];
                    right--;
                }

            }
        }
        return totalWater;
    }
}