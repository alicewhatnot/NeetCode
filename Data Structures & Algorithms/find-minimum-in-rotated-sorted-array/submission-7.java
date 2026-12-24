class Solution {
    public int findMin(int[] nums) {
        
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
        
        return nums[bottom];
    }
}