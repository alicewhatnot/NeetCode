class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> temperatureStack = new Stack<>();
        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {

            while (!temperatureStack.isEmpty() && temperatures[temperatureStack.peek()] < temperatures[i]) {
                int index = temperatureStack.pop();
                result[index] = i - index;
                
            }
            temperatureStack.push(i);
        }

        return result;
    }
}
