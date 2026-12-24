class Solution {
    public int search(int[] nums, int target) {

        int split = nums[nums.length - 1]; 

        int bottom = 0;
        int top = nums.length;

        while (bottom < top) {   
            int mid = bottom + (top - bottom) / 2;

            if (nums[mid] > split) {
                bottom = mid + 1;          
            } else {
                top = mid; 
            }
        }
        
        if (target > split) {
            top = bottom;
            bottom = 0;
        } else {
            top = nums.length;
        }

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
