class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> prev = new ArrayList<>();
        prev.add(1);
        ans.add(prev);
        
        for (int i = 1; i < numRows; ++i) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; ++j) {
                row.add((j == 0 || j == i) ? 1 : prev.get(j - 1) + prev.get(j));
            }
            ans.add(row);
            prev = row;
        }
        return ans;
    }
}