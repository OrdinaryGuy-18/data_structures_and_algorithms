class Solution {
    public String simplifyPath(String path) {
        String[] dirs = path.split("/");
        Deque<String> stack = new ArrayDeque<>();

        for (String dir : dirs) {
            if (dir.isEmpty() || dir.equals(".")) continue;

            if (dir.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else {
                stack.push(dir);
            }
        }

        if (stack.isEmpty()) return "/";

        StringBuilder simplePath = new StringBuilder();
        while (!stack.isEmpty()) {
            simplePath.insert(0, "/" + stack.pop());
        }
        return simplePath.toString();
    }
}