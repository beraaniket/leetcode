class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1, high = 2_000_000_000L;
        while(low <= high){
            long mid = low + (high - low) / 2;
            if(count(mid, a, b, c) >= n){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return (int)low;
    }
    private long count(long x, long a, long b, long c){
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        long count = x / a + x / b + x / c;
        count -= x / ab;
        count -= x / bc;
        count -= x / ac;
        count += x / abc;
        return count;
    }
    private static long gcd(long a, long b) {
        if (b == 0) {
            return Math.abs(a);
        }
        return gcd(b, a % b);
    }
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}