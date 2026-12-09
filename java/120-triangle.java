class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        List<List<Integer>> dp = new ArrayList<>();
        dp.add(Arrays.asList(triangle.get(0).get(0)));
        int n = triangle.size();

        for (int i = 0; i < n - 1; ++i) {
            List<Integer> curr = dp.get(i);
            List<Integer> next = new ArrayList<>();
            for (int j = 0; j < i + 2; ++j) {
                next.add(Integer.MAX_VALUE);
            }
            for (int j = 0; j < i + 1; ++j) {
                next.set(j, Math.min(next.get(j), triangle.get(i + 1).get(j) + curr.get(j)));

                next.set(j + 1, Math.min(next.get(j + 1), triangle.get(i + 1).get(j + 1) + curr.get(j)));
            }
            dp.add(next);
        }

        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < n; ++j) {
            ans = Math.min(ans, dp.get(n - 1).get(j));
        }
        return ans;
    }
}