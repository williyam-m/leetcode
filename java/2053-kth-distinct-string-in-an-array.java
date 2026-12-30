class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String str : arr) {
            map.merge(str, 1, Integer::sum);
        }
        for (String str : arr) {
            if (map.get(str) == 1 && --k == 0) {
                return str;
            } 
        }
        return "";
    }
}