class Solution {
    public String simplifyPath(String path) {
        String[] dirs = path.split("/");
        Deque<String> stack = new ArrayDeque<>();
        Deque<String> ansStack = new ArrayDeque<>();

        for (String dir : dirs) {
            if (dir.equals("") || dir.equals("."))
                continue;

            if (dir.equals("..")) {
                if (stack.isEmpty()) continue;
                else stack.pop();
            } else {
                stack.push(dir);
            }
        }

        while (!stack.isEmpty())
            ansStack.push(stack.pop());

        StringBuilder simplePath = new StringBuilder();
        for (String dir : ansStack) {
            simplePath.append("/");
            simplePath.append(dir);
        }
        return (ansStack.isEmpty())?"/":simplePath.toString();
    }
}