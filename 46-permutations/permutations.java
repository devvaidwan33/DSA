class Solution {
    // index represent which space we need to fill
    // i represent which elemnt we need to bring at index
    //ex 1,2,3   for i=0 we need all numbers 1,2,3 at index=0 then index become ++ for index i we need all numbers 1,2,3
    // so for loop should start from index for every index when ever solve calls then next loop should start form index
    //bcz  let say index =1 and i=0 ..lets say 1,0 swap first if we start loop from 0 the next time whenever loops start after call solve ,, it will start from 0 then we check for 1,0  which we already checked in 0th index 0,1
    private void swap(int[] nums, int i, int index){
        int temp=nums[i];
        nums[i]=nums[index];
        nums[index]=temp;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(nums,0, result);
        return result;
    }
    private void solve(int [] nums, int index , List<List<Integer>> result){
        if(index==nums.length){
            List<Integer>tempRes=new ArrayList<>();
            for( int num:nums){
                tempRes.add(num);
            }
            result.add(tempRes);
            return;
        }
        Set<Integer> set = new HashSet<>();
        for(int i=index; i<nums.length; i++){
            if(set.contains(nums[i])){
                continue;
            }
             swap(nums,i,index);
            set.add(nums[i]);
            solve(nums,index+1, result);
            swap(nums,i,index);

        }
    }
}