class Solution {
    public int search(int[] nums, int target) {

        int split = nums[nums.length - 1]; 

        int bottom = 0;
        int top = nums.length;

        while (bottom < top) {   
            int mid = bottom + (top - bottom) / 2;

            if (nums[mid] == target) { return mid; }

            if (nums[mid] > split) {
                // sorted is on the left

                if (target > split && target < nums[mid]) {
                    top = mid;
                } else {
                    bottom = mid + 1;
                }

            } else {
                // sorted is on the right

                if (target <= split && target > nums[mid]) {
                    bottom = mid + 1;
                } else {
                    top = mid;
                }
            }
        }
        
        return -1;
    }
}
