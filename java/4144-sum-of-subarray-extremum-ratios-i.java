class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;
        for (int i = 0; i < n; ++i) {
            int max = nums[i];
            int min = nums[i];
            for (int j = i + 1; j < n; ++j) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                ans += (double) max / min;
            }
        }
        return ans + n;
    }
}