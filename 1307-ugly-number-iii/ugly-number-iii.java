class Solution {
    public long gcd (long a ,long b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    public long lcm(long a ,long b){
        return (a/gcd(a,b)) *b;
    }
    
     public int nthUglyNumber(int n, int a, int b, int c) {
        long low=1;
        long high = 2000000007;
        long ab = lcm(a,b);
        long abc = lcm(ab,c);
        while(low<high){
            long mid = low+(high-low)/2;

            long count = mid/a+mid/b+mid/c-mid/lcm(a,b)-mid/lcm(b,c)-mid/lcm(a,c)+mid/lcm(ab,c);

            if(count>=n){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return (int)low;
    }
}