class Solution {
    public long maxProduct(int[] nums) {
        int first = 0;
        int secound = 0;
        for (int num : nums) {
            int abs = Math.abs(num);
            if (first <= abs) {
                secound = first;
                first = abs;
            }
            else if (secound < abs) {
                secound = abs;
            }
        }
        return (long) first * secound * 100000;
        /*
        int n = nums.length;
        Arrays.sort(nums);
        long first = (long) Math.abs(nums[0]) * Math.abs(nums[1]);
        long last = (long) Math.abs(nums[n - 2]) * Math.abs(nums[n - 1]);
        return Math.max((long) Math.abs(nums[0]) * Math.abs(nums[n - 1]), Math.max(first, last)) * 100000;
        */
    }
}