class Solution {
    public int trap(int[] height) {
        // isme hame dekhna hai ki left side ka bar chota hai ki right side ka
        // jonsa chota hoga usi side water trap ho payega 
        // so ek baar left side ki liye calculate kar lenge or ek baar right side ke liye
        int left=0;
        int right=height.length-1;
        int leftmax=0;
        int rightmax=0;
        int totalWater=0;
        while(left<=right){
            //this means that we are going to calculate the water from left side
            if(height[left]<height[right]){
                //aagr curr bar kin height jadya hai to water trap hi nhi hoga to us case m vo bar hi hamara leftmax hoga of us baar to skip karn denge
                // aagr curr bar chota hua to to water trap kar lenge min(leftmax,rightmax)-h{curr bar}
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