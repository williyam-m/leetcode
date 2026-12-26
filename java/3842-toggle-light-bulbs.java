class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int k = 101;
        int[] count = new int[k];
        for (int bulb : bulbs) {
            ++count[bulb];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i < k; ++i) {
            if (count[i] % 2 == 1) {
                ans.add(i);
            }
        }
        return ans;
    }
}