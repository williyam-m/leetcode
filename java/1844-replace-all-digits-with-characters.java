class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            sb.append(i % 2 == 0 ? s.charAt(i) : shift(s.charAt(i - 1), s.charAt(i) - '0'));
        }
        return sb.toString();
    }
    private char shift(char c, int n) {
        return (char) (c + n);
    }
}