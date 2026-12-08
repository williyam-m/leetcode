class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] suffix = new long[n];
        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; --i) {
            suffix[i] += suffix[i + 1] + nums[i];
        }
        long min = Long.MAX_VALUE;
        int index = 0;
        long prefix = 0;
        for (int i = 0; i < n; ++i) {
            prefix += nums[i];
            long first = prefix / (i + 1);
            long last = i < n - 1 ? suffix[i + 1] / (n - i - 1) : 0;
            if (Math.abs(first - last) < min) {
                index = i;
                min = Math.abs(first - last);
            }
        }
        return index;
    }
}