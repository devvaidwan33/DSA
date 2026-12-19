class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(nums,0,new ArrayList<>(),result);
        return result;
    }
    private void solve(int [] nums, int index, ArrayList<Integer> tempRes, List<List<Integer>> result){
        if(index == nums.length){
            result.add(new ArrayList<>(tempRes)); // we need every new temp for every base condn
            return;
        }
        tempRes.add(nums[index]);
        solve(nums,index+1,tempRes,result); // this call first pick every elemnt untill reach leaf node like [1,2,3]
        // then return to parent [1,2], 3 now next opern perform of backtrack array then just simply skip usig i++
        //without adding into array
         // like add kardo fir next p jao fir add kardo fir next p jao untill base cond hits
          // then after this first time skip cond hit when return to parent 
          // we backtrack bcz we need original aaray for that time i.e [1,2] without it we get [1,2,3] so here we cant get subset of [1,2]

        // here we pick an element 
        // now backtrack and return to original array and this time time do not pick i.e do not add into tempRes just 
        // make next fuc call
        tempRes.remove(tempRes.size()-1); // it takes input as an index
        // now make skip
        solve(nums,index+1, tempRes, result);

    }
}