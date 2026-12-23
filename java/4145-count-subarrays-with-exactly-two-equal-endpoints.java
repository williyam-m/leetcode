class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.merge(num, 1, Integer::sum);
        }
        int ans = 0;
        for (int value : map.values()) {
            ans += value - 1;
        }
        return ans;
    }
}