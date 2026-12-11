class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> evaluationStack = new Stack<>();

        Set<String> nonIntegerTokens = new HashSet<>();
        nonIntegerTokens.add("+");
        nonIntegerTokens.add("-");
        nonIntegerTokens.add("*");
        nonIntegerTokens.add("/");

        for (String token : tokens) {
            if (!nonIntegerTokens.contains(token)) {
                evaluationStack.push(Integer.valueOf(token));
            } else {
                int result = 0;
                int val2 = evaluationStack.pop();
                int val1 = evaluationStack.pop();

                switch (token) {
                    case "+" -> result = val1 + val2;
                    case "-" -> result = val1 - val2;
                    case "*" -> result = val1 * val2;
                    case "/" -> result = val1 / val2;
                }

                evaluationStack.push(result);
            }

        }

        return evaluationStack.pop();
    }
}
