class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> possibilities = new ArrayList<>();

        for (int targetIndex = 2; targetIndex < nums.length; targetIndex++) {
            
            if (targetIndex < nums.length - 1 && nums[targetIndex] == nums[targetIndex + 1]) {
                continue;
            }

            int index1 = 0;
            int index2 = targetIndex - 1;

            int total = nums[index1] + nums[index2];

            while (index1 < index2) {
                total = nums[index1] + nums[index2];


                if (total > -nums[targetIndex]) {
                    index2--;
                } else if (total < -nums[targetIndex]) {
                    index1++;
                } else {
                    possibilities.add(Arrays.asList(nums[index1], nums[index2], nums[targetIndex]));
                    index1++;
                    index2--;
        
                    while (index1 < index2 && nums[index1] == nums[index1 - 1]) {
                        index1++;
                    }
                    while (index1 < index2 && nums[index2] == nums[index2 + 1]) {
                        index2--;
                    }
                }
            }
        }
        
        return possibilities;
    }
}
