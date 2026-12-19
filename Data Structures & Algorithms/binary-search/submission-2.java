class Solution {
    public int search(int[] nums, int target) {
        int bottom = 0;
        int top = nums.length;   

        while (bottom < top) {   
            int mid = bottom + (top - bottom) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                top = mid;          
            } else {
                bottom = mid + 1;   
            }
        }

        return -1;
    }
}