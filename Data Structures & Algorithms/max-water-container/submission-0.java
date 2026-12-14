class Solution {
    public int maxArea(int[] heights) {
        int index1 = 0;
        int index2 = heights.length - 1;
        int maxVolume = 0;

        while (index1 < index2) {
            int newVolume = (index2 - index1) * Math.min(heights[index1], heights[index2]);

            if (heights[index1] < heights[index2]) {
                index1++;
            } else {
                index2--;
            }

            maxVolume = Math.max(maxVolume, newVolume);
        }

        return maxVolume;
    }
}
