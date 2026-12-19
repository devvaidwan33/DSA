class Solution {
    // index represent which space we need to fill
    // i represent which elemnt we need to bring at index
    // so aagr hum i=0 se start karete hai to i=0 index=0 hoga or new recursive call hogi jisme index=1 ho jayega or 0,1 swap ho jayenge jiise hamari approach ki 1 index ko fix karo or baki do ko swap karo but iise har index ke liye fixed postion hi change ho jayegi or extra combinations generate ho jaynge 
    // agr i=index rkhe to phli baar i or index same honge or aaps m change ho which gives same given aaray 1,2,3
    // first base cond ke baad jab parent p aayenge tab index = 0 i=0 then i change hokar 1 ho jayenge jise result 2,1,3 hoga
    //firse backtrack karenge is baar i=2 ho jayenga or is baar 3,2,1 generate hoga  
    // ab index=0 ke liye sare i cal hogye ab hame index =1 ke liye check karna hai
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
            
            set.add(nums[i]);
             swap(nums,i,index);
            solve(nums,index+1, result);
            swap(nums,i,index);

        }
    }
}