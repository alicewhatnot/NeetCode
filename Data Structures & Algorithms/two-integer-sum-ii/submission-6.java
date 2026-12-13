class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int index1 = 0;
        int index2 = numbers.length - 1;

        int total = numbers[index1] + numbers[index2];

        while (total != target) {
            if (total > target) {
                index2--;
            } else {
                index1++;
            }

            total = numbers[index1] + numbers[index2];
        }


        return new int[] {index1 + 1, index2 + 1};
    }
}
