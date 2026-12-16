class Solution {
    private boolean fuct(int low,int high,int num){
        if(low>high){
            return false;
        }
        int mid = low+(high-low)/2;
        long sqr = (long) mid*mid;
        if(sqr == num){
            return true;

        } else if(sqr<num){
            return fuct(mid+1,high,num);
        }else{
            return fuct(low,mid-1,num);
        }
    }
    public boolean isPerfectSquare(int num) {
        return fuct(1,num, num);
    }
}