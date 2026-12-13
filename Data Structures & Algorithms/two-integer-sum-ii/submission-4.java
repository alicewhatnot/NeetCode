class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int index1 = 0;
        int index2 = numbers.length - 1;

        int total = 0;

        while (numbers[index1] + numbers[index2] != target) {
            if (numbers[index1] + numbers[index2] > target) {
                index2--;
            } else {
                index1++;
            }
        }

        return new int[] {index1 + 1, index2 + 1};
    }
}
// 10

// 2 2 3 4 4 5 6 8 9

// 2 8