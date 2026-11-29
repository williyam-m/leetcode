class Solution {
    public int climbStairs(int n) {
        if (n <= 3) {
            return n;
        }
        int prev = 2;
        int curr = 3;
        while (--n > 2) {
            int temp = prev + curr;
            prev = curr;
            curr = temp;
        }
        return curr;
    }
}