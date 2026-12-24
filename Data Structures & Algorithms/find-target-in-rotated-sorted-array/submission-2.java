class Solution {
    public int search(int[] nums, int target) {

        int split = nums[nums.length - 1]; 
        boolean targetInLeft = target > split;

        int bottom = 0;
        int top = nums.length;

        while (bottom < top) {   
            int mid = bottom + (top - bottom) / 2;

            if (nums[mid] == target) { return mid; }

            boolean midInLeft = nums[mid] > split;

            if (midInLeft == targetInLeft) {
                // In the same section
                if (nums[mid] < target) {
                    bottom = mid + 1;
                } else {
                    top = mid;
                }
            } else if (targetInLeft) {
                top = mid;         // Mid is too right
            } else {
                bottom = mid + 1;  // Mid is too left
            }
        }
        
        return -1;
    }
}
