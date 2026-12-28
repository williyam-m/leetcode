class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (t > 0 && x < 100) {
            if (x < 70) {
                if (t - fastRate < 0) {
                    break;
                }
                t -= fastRate;
            }
            else if (x >= 70) {
                if (t - slowRate < 0) {
                    break;
                }
                t -= slowRate;
            }
            ++x;
        }
        return x;
    }
}