class Solution {
    public int findMin(int[] nums) {
        
        int split = nums[nums.length - 1]; 

        int bottom = 0;
        int top = nums.length;

        int minimum = Integer.MAX_VALUE;

        while (bottom < top) {   
            int mid = bottom + (top - bottom) / 2;

            if (nums[mid] > split) {
                bottom = mid + 1;          
            } else {
                top = mid; 
                minimum = Math.min(minimum, nums[mid]);  
            }
        }
        
        return minimum;
    }
}