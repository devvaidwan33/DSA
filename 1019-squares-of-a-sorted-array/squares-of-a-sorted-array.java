class Solution {
    public int[] sortedSquares(int[] nums) {
        int [] answer = new int[nums.length];
        int left=0;
        int right =nums.length-1;
        int k=nums.length-1;
        while(left<=right){
            int leftsqr = nums[left]*nums[left];
            int rightsqr = nums[right]*nums[right];
            if(leftsqr < rightsqr){
                answer[k]=rightsqr;
                right--;
                k--;
            }
            else{
                answer[k]=leftsqr;
                left++;
                k--;
            }
        }
        return answer;
    }
}