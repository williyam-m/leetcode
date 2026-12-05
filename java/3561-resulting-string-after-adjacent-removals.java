class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (stack.isEmpty() || !isConsecutive(stack.peek(), c)) {
                stack.add(c);
            }
            else {
                stack.pop();
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
    private boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 || Math.abs(a - b) == 25;
    }
}