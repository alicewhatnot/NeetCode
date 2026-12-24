class Solution {
    public int findMin(int[] nums) {
        
        int split = nums[nums.length - 1]; 

        int bottom = 0;
        int top = nums.length;
        int mid = nums[0];

        int minimum = Integer.MAX_VALUE;

        while (bottom < top) {   
            mid = bottom + (top - bottom) / 2;
            System.out.println(bottom + " " + top + "   " + nums[mid]);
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