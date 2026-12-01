class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = LCM(a, b);
        long bc = LCM(c, b);
        long ac = LCM(a, c);
        long abc = LCM(ab, c);

        long lo = 1;
        long hi = 2000000000L;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (count(mid, a, b, c, ab, ac, bc, abc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private long count(
            long x,
            long a,
            long b,
            long c,
            long lab,
            long lac,
            long lbc,
            long labc) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    public long LCM(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    public long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}