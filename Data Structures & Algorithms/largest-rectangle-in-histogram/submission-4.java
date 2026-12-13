class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> heightStack = new Stack<>();
        Stack<Integer> indexStack = new Stack<>();

        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
        
            int start = i;
            while (!heightStack.isEmpty() && heightStack.peek() > heights[i]) {
                start = indexStack.pop();
                int area = (i - start) * heightStack.pop();
                maxArea = Math.max(maxArea, area);
            }
            indexStack.push(start);
            heightStack.push(heights[i]);
        }

        while (!heightStack.isEmpty()) {
            int newArea = (heights.length - indexStack.pop()) * heightStack.pop();

            maxArea = Math.max(maxArea, newArea);
        }

        return maxArea;

    }
}
