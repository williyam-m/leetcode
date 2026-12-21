class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            int m = word.length();
            if (i == n) {
                return true;
            }
            if (i + m > n) {
                return false;
            }
            else if (!s.substring(i, i + m).equals(word)) {
                return false;
            }
            i += m;
        }
        return i == n;
    }
}