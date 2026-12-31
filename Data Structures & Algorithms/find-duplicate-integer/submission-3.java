class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[nums[0]];

        while (fast != slow) {
            fast = nums[nums[fast]];
            slow = nums[slow];
        }

        int slower = 0;

        while (slower != slow) {
            slow = nums[slow];
            slower = nums[slower];
        }

        return slower;
    }
}
