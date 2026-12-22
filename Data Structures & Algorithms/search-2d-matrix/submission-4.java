class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int outerBottom = 0;
        int innerBottom = 0;

        int outerTop = matrix.length;
        int innerTop = matrix[0].length;

        int outerMid = outerBottom + (outerTop - outerBottom) / 2;
        int innerMid = innerBottom + (innerTop - innerBottom) / 2;

        while (outerBottom < outerTop) {
            outerMid = outerBottom + (outerTop - outerBottom) / 2;

            System.out.println("Checking " + outerMid + " " + innerMid);

            if (matrix[outerMid][innerBottom] > target) {
                outerTop = outerMid;
            } else if (matrix[outerMid][innerTop - 1] < target) {
                outerBottom = outerMid + 1;
            } else {
                break;
            }

        }

        while (innerBottom < innerTop) {
            innerMid = innerBottom + (innerTop - innerBottom) / 2;

            System.out.println("Checking " + outerMid + " " + innerMid);

            if (matrix[outerMid][innerMid] == target) {
                return true;
            } else if (matrix[outerMid][innerMid] > target) {
                innerTop = innerMid;
            } else {
                innerBottom = innerMid + 1;
            }
        }

        return false;
    }
}
