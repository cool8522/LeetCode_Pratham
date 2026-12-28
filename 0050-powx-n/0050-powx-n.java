class Solution {
    private double fuct(double x,long n){
        if(n==0||x==1.0){
            return 1;
        }
        if(n%2==0){
            return fuct(x*x,n/2);
        }
        return x*fuct(x,n-1);
    }

    public double myPow(double x, int n) {
        long num = n;
        if(num<0){
            return (1.0/fuct(x,-num));
        }
        return fuct(x,num);
    }
}