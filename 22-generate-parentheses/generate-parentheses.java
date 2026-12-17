class Solution {
    public List<String> generateParenthesis(int n) {
        int open=n;
        // open = How many opening brackets ( are still available.
        int close=n;
        // open = How many opening brackets ( are still available.
        List<String> result= new ArrayList<>();
        // we need to generate all possible combination of ()
        // so we use two if condition and in both we call solve which give us two possiblities at every place
        //so think like a tree at leaf node one base condtion hit and it add str into result but it will not terminate recusrsion direct to main func bcz this leaf solve will call by its parent 
        // so it return back to its parent and check for another if cond...if its true then it again call solve 
        //if not to 100 per base cond call hogi 
        // vo add karegi str to res m or then return to its parent where next if check for next possibilities
       
        solve(open,close,"",result);
        return result;
    }

    private void solve(int open, int close, String str, List<String> result){
        if(open==0 && close ==0){
            result.add(str);
            return;
        }
        if(open>0){
            solve(open-1,close,str+"(", result);
        }
        if(open<close){
            solve(open,close-1, str+")",result);
        }
    }
}