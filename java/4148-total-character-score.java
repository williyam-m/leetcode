class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] count = new int[26];
        for (char c : word.toCharArray()) {
            ++count[c - 'a'];
        }
        int ans = 0;
        for (int i = 0; i < chars.length(); ++i) {
            ans += Math.min(count[chars.charAt(i) - 'a'], limits[i]);
        }
        return ans;
    }
}