class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (stack.isEmpty())
                stack.push(ch);
            else {
                if (stack.peek() == ch)
                    stack.pop();
                else
                    stack.push(ch);
            }
        }

        char[] result = new char[stack.size()];
        for (int idx = stack.size() - 1; idx >= 0; idx--)
            result[idx] = stack.pop();
        return new String(result);
    }
}