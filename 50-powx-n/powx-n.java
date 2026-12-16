class Solution {
    public double myPow(double x, int n) {
        double res=0;
        if(n==Integer.MIN_VALUE){
            n=Integer.MAX_VALUE;
            res=solve(x,n);
            res= res*x;
            return 1.0/res;
        }
        
        if(n<0){
             n=-n;
             res=solve(x,n);
             return 1.0/res;
        }
       res= solve(x,n);
       return res;
    }
    private double solve (double x, int n){
        if(n==0) return 1.0;
        double half=0;
        
        if(n%2==0){
            half=solve(x,(n/2));
            return half*half;
        }
        else{
            half=solve(x,(n/2));
            return half*half*x;
        }
    }
}