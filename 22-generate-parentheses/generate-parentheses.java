class Solution {
    public List<String> generateParenthesis(int n) {
        int open=n;
        int close=n;
        List<String> result= new ArrayList<>();
       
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