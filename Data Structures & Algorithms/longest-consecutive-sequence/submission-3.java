class Solution {
    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        HashSet<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int count = 1;
        int temp = 0;

        for (int i = 0; i < nums.length; i++) {
            if (!numSet.contains(nums[i] - 1)) {
                while (numSet.contains(nums[i] + temp)) {
                    temp+=1;
                }
                count = Math.max(count, temp);
                temp = 0;
            }
        }

        return count;

    }
}
