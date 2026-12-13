class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        for (int x : nums) {
            long val = x;
            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }

            if (val < min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }

        final long BOUND = 100_000L;

        // 1. Keep the two largest numbers and replace a third element with +10^5
        long candPos = max1 * max2 * BOUND;

        // 2. Keep the two smallest numbers and replace a third element with +10^5
        long candNegPairPos = min1 * min2 * BOUND;

        // 3. Keep one largest and one smallest number and replace a third element with -10^5
        long candMixedNeg = max1 * min1 * (-BOUND);

        return Math.max(candPos, Math.max(candNegPairPos, candMixedNeg));
    }
}