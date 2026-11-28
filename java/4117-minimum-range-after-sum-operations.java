class Solution {
    public int minRange(int a, int b, int c) {
        Integer[] arr = {a, b, c};
        Arrays.sort(arr, Collections.reverseOrder());
        int min = a + b + c;
        while (min > (arr[0] - arr[2])) {
            min = arr[0] - arr[2];
            arr[0] = arr[1] + arr[2];
            Arrays.sort(arr, Collections.reverseOrder());
        }
        return min;
    }
}