class Solution {
    private int fuct(int low,int high,int x){
        if(low>high){
            return high;
        }
        int mid = low+(high-low)/2;
        long sqr = (long) mid * mid;
        if(sqr==x){
            return mid;
        }else if(sqr<x){
            return fuct(mid+1,high,x);
        }
        else{
            return fuct(low,mid-1,x);
        }
    }
    public int mySqrt(int x) {
        return fuct(0, x, x);
    }
}