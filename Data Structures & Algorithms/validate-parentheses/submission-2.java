class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        stack.push('.');

        for (int i = 0; i < s.length(); i++) {
            char bracket = s.charAt(i);

            char stackTop = stack.peek();

            switch (stackTop) {
                case '(' -> {
                    if (bracket == ')') {
                        stack.pop();
                    } else {
                        stack.push(bracket);
                    }
                }
                case '{' -> {
                    if (bracket == '}') {
                        stack.pop();
                    } else {
                        stack.push(bracket);
                    }
                }
                case '[' -> {
                    if (bracket == ']') {
                        stack.pop();
                    } else {
                        stack.push(bracket);
                    }
                }
                default -> stack.push(bracket);
            }
        }

        stack.pop();
        return stack.isEmpty();
    }
}
