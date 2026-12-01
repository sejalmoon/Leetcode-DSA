class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long lab = lcm(a, b);
        long lbc = lcm(b, c);
        long lac = lcm(a, c);
        long labc = lcm(lab, c);

        long low = 0;
        long high = 2000000000L;

        while(low < high){
            long mid = low + (high - low)/2;
            if(ugly(mid, a, b, c, lab, lbc, lac, labc) >= n){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        return (int) low;
        
    }

    private long ugly(long x, long a, long b, long c, long lab, long lbc, long lac, long labc){
        return x/a + x/b + x/c - x/lab - x/lbc - x/lac + x/labc;
    }

    private long lcm(long a, long b){
        return (a/gcd(a, b))*b;
    }

    private long gcd(long a, long b){
        while(b != 0){
            long temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
}