class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int num : nums) {
            if (!set.contains(reverse(num))) {
                return num;
            }
        }
        return -1;
    }
    private int reverse (int num) {
        int ans = 0;
        while (num > 0) {
            ans *= 10;
            ans += num % 10;
            num /= 10;
        }
        return ans;
    }
}