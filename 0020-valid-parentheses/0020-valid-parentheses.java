class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(')
                stack.push(')');
            else if (ch == '[')
                stack.push(']');
            else if (ch == '{')
                stack.push('}');
            else {
                if (stack.isEmpty() || ch!=stack.peek())
                    return false;
                else
                    stack.pop();
            }
        }

        if (stack.isEmpty())
            return true;
        return false;
    }
}