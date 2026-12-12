class Solution {
    public long maxProduct(int[] nums) {
        long M = 100_000L;

        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;
        long abs1 = 0L, abs2 = 0L;

        for (int num : nums) {
            long val = num;

            if (val > max1) {
                max3 = max2;
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max3 = max2;
                max2 = val;
            } else if (val > max3) {
                max3 = val;
            }

            if (val < min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }

            long absVal = Math.abs(val);
            if (absVal > abs1) {
                abs2 = abs1;
                abs1 = absVal;
            } else if (absVal > abs2) {
                abs2 = absVal;
            }
        }

        long bestWithoutReplacement = Math.max(max1 * max2 * max3, min1 * min2 * max1);
        long bestWithReplacement = M * abs1 * abs2;

        return Math.max(bestWithoutReplacement, bestWithReplacement);
    }
}