class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long l=Math.min(a,Math.min(b,c));
        long r=l*n;

        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);

        long abc=lcm(ab,c);

        long ans=-1;

        while(l<=r){

            long mid=l+(r-l)/2;
            long num=solve(mid,a,b,c,ab,bc,ac,abc);

            if(num>=n){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return (int)ans;
    }
    public long gcd(long a,long b){
        return b==0?a:gcd(b,a%b);
    }
    public long lcm(long a,long b){
        return ((a/gcd(a,b))*b);
    }
    public long solve(long mid,long a,long b,long c,long ab,long bc,long ac,long abc){
        return mid/a+mid/b+mid/c-mid/ab-mid/bc-mid/ac+mid/abc;
    }
}
