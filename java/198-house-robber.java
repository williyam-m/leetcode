class Solution {
    public int rob(int[] nums) {
        int prev_max = 0;
        int curr_max = 0;
        for (int i = 0; i < nums.length; ++i) {
            int max =  Math.max(curr_max, prev_max + nums[i]);
            prev_max = curr_max;
            curr_max = max;
        }
        return curr_max;
    }
}