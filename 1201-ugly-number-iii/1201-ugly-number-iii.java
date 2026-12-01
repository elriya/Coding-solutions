class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = countUgly(mid, la, lb, lc, ab, ac, bc, abc);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long ac, long bc, long abc) {
        return (x / a) + (x / b) + (x / c)
             - (x / ab) - (x / ac) - (x / bc)
             + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        long g = gcd(x, y);
        long res = (x / g) * y;
        return Math.min(res, 4_000_000_000_000_000_000L);
    }
}