class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int secound = -1;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) {
                continue;
            }
            int digit = c - '0';
            if (digit > first) {
                secound = first;
                first = digit;
            }
            else if (digit < first && digit > secound) {
                secound = digit;
            }
        }
        return secound;
    }
}