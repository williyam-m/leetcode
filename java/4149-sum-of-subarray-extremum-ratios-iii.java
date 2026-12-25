class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 1;
        int seq = 1;
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i - 1] == nums[i]) {
                ++seq;
            }
            else {
                seq = 1;
            }
            ans += seq;
        }
        return ans;
    }
}